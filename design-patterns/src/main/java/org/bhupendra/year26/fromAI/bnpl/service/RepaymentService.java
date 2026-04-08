package org.bhupendra.year26.fromAI.bnpl.service;

import org.bhupendra.year26.fromAI.bnpl.exception.InstallmentNotFoundException;
import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;
import org.bhupendra.year26.fromAI.bnpl.model.Installment;
import org.bhupendra.year26.fromAI.bnpl.model.User;
import org.bhupendra.year26.fromAI.bnpl.repository.InstallmentRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.OrderRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class RepaymentService {
    private final InstallmentRepository installmentRepository;
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final CreditScoreService creditScoreService;

    public RepaymentService(InstallmentRepository installmentRepository, OrderRepository orderRepository,
                            UserService userService, CreditScoreService creditScoreService) {
        this.installmentRepository = installmentRepository;
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.creditScoreService = creditScoreService;
    }

    public void payInstallment(String installmentId) {
        Installment inst = installmentRepository.getById(installmentId);
        if (inst == null) {
            throw new InstallmentNotFoundException("Installment not found: " + installmentId);
        }
        if (!inst.isPending()) {
            throw new IllegalStateException("Installment already paid: " + installmentId);
        }
        inst.markPaid();
        BNPLOrder order = orderRepository.getById(inst.getOrderId());
        User user = userService.getById(order.getUserId());
        user.releaseCredit(inst.getAmount());
        creditScoreService.recordOnTimePayment(user);
    }

    public List<Installment> getPendingInstallments(String userId) {
        return installmentRepository.getPendingByUserId(userId, orderRepository);
    }

    public List<Installment> getInstallmentsByOrder(String orderId) {
        return installmentRepository.getByOrderId(orderId);
    }

    /** Installments due within the given number of days (for reminders). */
    public List<Installment> getUpcomingDueInstallments(String userId, int withinDays) {
        LocalDate today = LocalDate.now();
        LocalDate end = today.plusDays(withinDays);
        return getPendingInstallments(userId).stream()
            .filter(i -> !i.getDueDate().isBefore(today) && !i.getDueDate().isAfter(end))
            .sorted((a, b) -> a.getDueDate().compareTo(b.getDueDate()))
            .collect(Collectors.toList());
    }
}
