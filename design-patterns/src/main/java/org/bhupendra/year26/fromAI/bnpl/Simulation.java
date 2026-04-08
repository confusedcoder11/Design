package org.bhupendra.year26.fromAI.bnpl;

import org.bhupendra.year26.fromAI.bnpl.dto.EligibilityResult;
import org.bhupendra.year26.fromAI.bnpl.dto.PaymentSchedule;
import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;
import org.bhupendra.year26.fromAI.bnpl.model.EMIPlan;
import org.bhupendra.year26.fromAI.bnpl.model.Installment;
import org.bhupendra.year26.fromAI.bnpl.model.User;
import org.bhupendra.year26.fromAI.bnpl.repository.EMIPlanRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.InstallmentRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.OrderRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.UserRepository;
import org.bhupendra.year26.fromAI.bnpl.service.BNPLService;
import org.bhupendra.year26.fromAI.bnpl.service.CreditScoreService;
import org.bhupendra.year26.fromAI.bnpl.service.ReminderService;
import org.bhupendra.year26.fromAI.bnpl.service.RepaymentService;
import org.bhupendra.year26.fromAI.bnpl.service.UserService;
import org.bhupendra.year26.fromAI.bnpl.strategy.CreditScoreBasedLimitCalculator;
import org.bhupendra.year26.fromAI.bnpl.strategy.FlatEMICalculator;
import org.bhupendra.year26.fromAI.bnpl.strategy.SpendingLimitCalculator;

import java.math.BigDecimal;
import java.util.List;

public class Simulation {

    public static void main(String[] args) {
        // Repositories (transaction persistence)
        UserRepository userRepository = new UserRepository();
        OrderRepository orderRepository = new OrderRepository();
        EMIPlanRepository emiPlanRepository = new EMIPlanRepository();
        InstallmentRepository installmentRepository = new InstallmentRepository();

        // EMI plans (3/6/12 months, 0% or low interest)
        emiPlanRepository.save(new EMIPlan("3M-0", 3, BigDecimal.ZERO, "3 months, 0%"));
        emiPlanRepository.save(new EMIPlan("6M-0", 6, BigDecimal.ZERO, "6 months, 0%"));
        emiPlanRepository.save(new EMIPlan("12M-0", 12, BigDecimal.ZERO, "12 months, 0%"));

        CreditScoreService creditScoreService = new CreditScoreService(installmentRepository, orderRepository);

        SpendingLimitCalculator limitCalculator = new CreditScoreBasedLimitCalculator();

        UserService userService = new UserService(userRepository, creditScoreService, limitCalculator);

        BNPLService bnplService = new BNPLService(orderRepository, userService, emiPlanRepository,
                installmentRepository, new FlatEMICalculator(), creditScoreService, limitCalculator);

        RepaymentService repaymentService = new RepaymentService(installmentRepository, orderRepository, userService, creditScoreService);

        ReminderService reminderService = new ReminderService(repaymentService);

        // ---------- 1. Credit Score & Spending Limit ----------
        System.out.println("=== 1. User registration (credit score → spending limit) ===");
        User user = userService.register("Rahul", "rahul@example.com", null, 680);
        System.out.println("UserId: " + user.getUserId() + " | Credit score: " + user.getCreditScore() +
                " | Spending limit (from score): " + user.getCreditLimit());
        System.out.println("Available credit: " + user.getAvailableCredit());

        // ---------- 2. Eligibility check (score + history + available credit) ----------
        BigDecimal orderAmount = new BigDecimal("24000");
        EligibilityResult eligibility = bnplService.checkEligibility(user.getUserId(), orderAmount);
        System.out.println("\n=== 2. Eligibility check for amount " + orderAmount + " ===");
        System.out.println("Eligible: " + eligibility.isEligible() + " | Reason: " + eligibility.getReason());
        System.out.println("Requested: " + eligibility.getRequestedAmount() + " | Available: " + eligibility.getAvailableCredit() +
                " | Limit: " + eligibility.getSpendingLimit() + " | Score: " + eligibility.getCreditScore());

        // ---------- 3. Place BNPL order (transaction persisted) ----------
        BNPLOrder order = bnplService.placeBNPLOrder("ORD-001", user.getUserId(), orderAmount, "6M-0");
        System.out.println("\n=== 3. BNPL order placed (transaction stored) ===");
        System.out.println("OrderId: " + order.getOrderId() + " | Amount: " + order.getOrderAmount() +
                " | EMI: " + order.getEmiAmount() + " x " + order.getTenureMonths());
        System.out.println("Available credit after order: " + userService.getAvailableCredit(user.getUserId()));

        // ---------- 4. Payment schedule (due date + amount per installment) ----------
        PaymentSchedule schedule = bnplService.getPaymentSchedule(order.getOrderId());
        System.out.println("\n=== 4. Payment schedule for order " + schedule.getOrderId() + " ===");
        schedule.getEntries().forEach(e -> System.out.println("  " + e));

        // ---------- 5. List installments ----------
        List<Installment> installments = repaymentService.getInstallmentsByOrder(order.getOrderId());
        System.out.println("\n=== 5. Installments ===");
        installments.forEach(i -> System.out.println("  " + i.getInstallmentNumber() + " - " + i.getAmount() + " due " + i.getDueDate() + " [" + i.getStatus() + "]"));

        // ---------- 6. Pay installments (real-time credit score update) ----------
        System.out.println("\n=== 6. Pay installments (credit score updates on-time) ===");
        int scoreBefore = user.getCreditScore();
        repaymentService.payInstallment(installments.get(0).getInstallmentId());
        System.out.println("Paid installment 1. Score before: " + scoreBefore + " → after: " + user.getCreditScore());
        repaymentService.payInstallment(installments.get(1).getInstallmentId());
        System.out.println("Paid installment 2. Score now: " + user.getCreditScore());
        System.out.println("Available credit after 2 payments: " + userService.getAvailableCredit(user.getUserId()));

        // ---------- 7. Upcoming payment reminders (bonus) ----------
        List<String> reminders = reminderService.getReminderMessages(user.getUserId(), 30);
        System.out.println("\n=== 7. Upcoming payment reminders (next 30 days) ===");
        if (reminders.isEmpty()) {
            System.out.println("  No installments due in the next 30 days (or all paid).");
        } else {
            reminders.forEach(m -> System.out.println("  " + m));
        }

        // ---------- 8. Second order (eligibility with reduced limit) ----------
        System.out.println("\n=== 8. Second order - partial limit used ===");
        BigDecimal secondAmount = new BigDecimal("30000");
        EligibilityResult elig2 = bnplService.checkEligibility(user.getUserId(), secondAmount);
        System.out.println("Eligible for " + secondAmount + ": " + elig2.isEligible() + " | " + elig2.getReason());
        if (elig2.isEligible()) {
            bnplService.placeBNPLOrder("ORD-002", user.getUserId(), secondAmount, "3M-0");
            System.out.println("Second BNPL order placed.");
        } else {
            System.out.println("Cannot place second order - " + elig2.getReason());
        }

        // ---------- 9. Pending installments ----------
        List<Installment> pending = repaymentService.getPendingInstallments(user.getUserId());
        System.out.println("\n=== 9. Pending installments for user: " + pending.size() + " ===");
        pending.forEach(i -> System.out.println("  Order " + i.getOrderId() + " EMI #" + i.getInstallmentNumber() + " " + i.getAmount() + " due " + i.getDueDate()));
    }
}
