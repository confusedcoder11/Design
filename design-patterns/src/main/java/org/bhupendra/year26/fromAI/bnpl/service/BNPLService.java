package org.bhupendra.year26.fromAI.bnpl.service;

import org.bhupendra.year26.fromAI.bnpl.dto.EligibilityResult;
import org.bhupendra.year26.fromAI.bnpl.dto.PaymentSchedule;
import org.bhupendra.year26.fromAI.bnpl.dto.PaymentScheduleEntry;
import org.bhupendra.year26.fromAI.bnpl.enums.PaymentType;
import org.bhupendra.year26.fromAI.bnpl.exception.IneligibleUserException;
import org.bhupendra.year26.fromAI.bnpl.exception.InsufficientCreditLimitException;
import org.bhupendra.year26.fromAI.bnpl.exception.OrderNotFoundException;
import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;
import org.bhupendra.year26.fromAI.bnpl.model.EMIPlan;
import org.bhupendra.year26.fromAI.bnpl.model.Installment;
import org.bhupendra.year26.fromAI.bnpl.model.User;
import org.bhupendra.year26.fromAI.bnpl.repository.EMIPlanRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.InstallmentRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.OrderRepository;
import org.bhupendra.year26.fromAI.bnpl.strategy.EMICalculator;
import org.bhupendra.year26.fromAI.bnpl.strategy.SpendingLimitCalculator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class BNPLService {
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final EMIPlanRepository emiPlanRepository;
    private final InstallmentRepository installmentRepository;
    private final EMICalculator emiCalculator;
    private final CreditScoreService creditScoreService;
    private final SpendingLimitCalculator spendingLimitCalculator;

    public BNPLService(OrderRepository orderRepository, UserService userService,
                       EMIPlanRepository emiPlanRepository, InstallmentRepository installmentRepository,
                       EMICalculator emiCalculator, CreditScoreService creditScoreService,
                       SpendingLimitCalculator spendingLimitCalculator) {
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.emiPlanRepository = emiPlanRepository;
        this.installmentRepository = installmentRepository;
        this.emiCalculator = emiCalculator;
        this.creditScoreService = creditScoreService;
        this.spendingLimitCalculator = spendingLimitCalculator;
    }

    /**
     * Eligibility check based on credit score, transaction history (overdue), and available credit.
     */
    public EligibilityResult checkEligibility(String userId, BigDecimal amount) {
        User user = userService.getById(userId);
        BigDecimal spendingLimit = user.getCreditLimit();
        BigDecimal available = user.getAvailableCredit();
        int score = user.getCreditScore();

        if (score < User.MIN_ELIGIBLE_SCORE) {
            return new EligibilityResult(false,
                "Credit score too low. Minimum required: " + User.MIN_ELIGIBLE_SCORE + ", yours: " + score,
                amount, available, spendingLimit, score);
        }
        if (creditScoreService.hasExcessiveOverdue(userId)) {
            return new EligibilityResult(false,
                "Too many overdue installments. Clear dues to use BNPL again.",
                amount, available, spendingLimit, score);
        }
        if (available.compareTo(amount) < 0) {
            return new EligibilityResult(false,
                "Insufficient credit. Available: " + available + ", Required: " + amount,
                amount, available, spendingLimit, score);
        }
        return new EligibilityResult(true, "Eligible for BNPL.", amount, available, spendingLimit, score);
    }

    public BNPLOrder placeBNPLOrder(String orderId, String userId, BigDecimal orderAmount, String emiPlanId) {
        EligibilityResult eligibility = checkEligibility(userId, orderAmount);
        if (!eligibility.isEligible()) {
            throw new IneligibleUserException(eligibility.getReason());
        }
        User user = userService.getById(userId);
        if (user.getAvailableCredit().compareTo(orderAmount) < 0) {
            throw new InsufficientCreditLimitException(
                    "Insufficient credit. Available: " + user.getAvailableCredit() + ", Required: " + orderAmount);
        }
        EMIPlan plan = emiPlanRepository.getById(emiPlanId);
        if (plan == null) {
            throw new IllegalArgumentException("EMI plan not found: " + emiPlanId);
        }

        BigDecimal emiAmount = emiCalculator.calculateEMI(orderAmount, plan);
        BNPLOrder order = new BNPLOrder(orderId, userId, orderAmount, PaymentType.BNPL,
                emiPlanId, plan.getTenureMonths(), emiAmount);
        user.useCredit(orderAmount);
        orderRepository.save(order);

        LocalDate dueDate = LocalDate.now().plusMonths(1);
        for (int i = 1; i <= plan.getTenureMonths(); i++) {
            String instId = "INST-" + orderId + "-" + i;
            Installment inst = new Installment(instId, orderId, i, emiAmount, dueDate);
            order.addInstallment(inst);
            installmentRepository.save(inst);
            dueDate = dueDate.plusMonths(1);
        }
        return order;
    }

    public BNPLOrder getOrder(String orderId) {
        BNPLOrder order = orderRepository.getById(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order not found: " + orderId);
        }
        return order;
    }

    /** Returns payment schedule (due date and amount per installment) for an order. */
    public PaymentSchedule getPaymentSchedule(String orderId) {
        BNPLOrder order = getOrder(orderId);
        List<Installment> installments = installmentRepository.getByOrderId(orderId);
        List<PaymentScheduleEntry> entries = installments.stream()
            .map(i -> new PaymentScheduleEntry(i.getInstallmentNumber(), i.getAmount(), i.getDueDate(), i.getStatus()))
            .collect(Collectors.toList());
        return new PaymentSchedule(orderId, entries);
    }

    /** Simple eligibility check (for backward compatibility). */
    public boolean isEligibleForAmount(String userId, BigDecimal amount) {
        return checkEligibility(userId, amount).isEligible();
    }
}
