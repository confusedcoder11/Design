package org.bhupendra.year26.fromAI.bnpl.service;

import org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder;
import org.bhupendra.year26.fromAI.bnpl.model.Installment;
import org.bhupendra.year26.fromAI.bnpl.model.User;
import org.bhupendra.year26.fromAI.bnpl.enums.InstallmentStatus;
import org.bhupendra.year26.fromAI.bnpl.repository.InstallmentRepository;
import org.bhupendra.year26.fromAI.bnpl.repository.OrderRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Manages credit score for users: initial score, and updates based on
 * repayment history (on-time payments improve score; late/overdue reduce it).
 */
public class CreditScoreService {
    private static final int DEFAULT_NEW_USER_SCORE = 650;
    private static final int SCORE_INCREASE_ON_TIME_PAYMENT = 5;
    private static final int SCORE_DECREASE_LATE = 15;
    private static final int SCORE_DECREASE_OVERDUE = 25;
    private static final int MAX_OVERDUE_FOR_ELIGIBILITY = 2;

    private final InstallmentRepository installmentRepository;
    private final OrderRepository orderRepository;

    public CreditScoreService(InstallmentRepository installmentRepository, OrderRepository orderRepository) {
        this.installmentRepository = installmentRepository;
        this.orderRepository = orderRepository;
    }

    /**
     * Initial credit score for a new user with no transaction history.
     */
    public int getInitialCreditScore() {
        return DEFAULT_NEW_USER_SCORE;
    }

    /**
     * Update user's credit score after an on-time payment.
     */
    public void recordOnTimePayment(User user) {
        int newScore = Math.min(User.MAX_CREDIT_SCORE, user.getCreditScore() + SCORE_INCREASE_ON_TIME_PAYMENT);
        user.setCreditScore(newScore);
    }

    /**
     * Update user's credit score after a late payment (LATE status).
     */
    public void recordLatePayment(User user) {
        int newScore = Math.max(User.MIN_CREDIT_SCORE, user.getCreditScore() - SCORE_DECREASE_LATE);
        user.setCreditScore(newScore);
    }

    /**
     * Update user's credit score after an overdue payment (OVERDUE status).
     */
    public void recordOverduePayment(User user) {
        int newScore = Math.max(User.MIN_CREDIT_SCORE, user.getCreditScore() - SCORE_DECREASE_OVERDUE);
        user.setCreditScore(newScore);
    }

    /**
     * Recompute credit score from transaction history: utilization and payment behaviour.
     * Utilization = usedCredit/creditLimit (lower is better). Payment behaviour from installment statuses.
     */
    public void recomputeScoreFromHistory(User user) {
        String userId = user.getUserId();
        List<BNPLOrder> orders = orderRepository.getByUserId(userId);
        int paidOnTime = 0;
        int paidLate = 0;
        int overdue = 0;
        for (org.bhupendra.year26.fromAI.bnpl.model.BNPLOrder order : orders) {
            List<Installment> installments = installmentRepository.getByOrderId(order.getOrderId());
            for (Installment i : installments) {
                if (i.getStatus() == InstallmentStatus.PAID) paidOnTime++;
                else if (i.getStatus() == InstallmentStatus.LATE) paidLate++;
                else if (i.getStatus() == InstallmentStatus.OVERDUE) overdue++;
            }
        }
        double utilization = user.getCreditLimit().compareTo(BigDecimal.ZERO) > 0
            ? user.getUsedCredit().divide(user.getCreditLimit(), 4, RoundingMode.HALF_UP).doubleValue()
            : 0;
        int base = DEFAULT_NEW_USER_SCORE;
        base += paidOnTime * 2;
        base -= paidLate * 10;
        base -= overdue * 20;
        if (utilization > 0.8) base -= 30;
        else if (utilization > 0.5) base -= 10;
        user.setCreditScore(Math.max(User.MIN_CREDIT_SCORE, Math.min(User.MAX_CREDIT_SCORE, base)));
    }

    /**
     * Count of overdue installments for this user (used in eligibility).
     */
    public long countOverdueInstallments(String userId) {
        List<Installment> pending = installmentRepository.getPendingByUserId(userId, orderRepository);
        return pending.stream().filter(i -> i.getStatus() == InstallmentStatus.OVERDUE).count();
    }

    /**
     * Whether user has too many overdue installments to be eligible for new BNPL.
     */
    public boolean hasExcessiveOverdue(String userId) {
        return countOverdueInstallments(userId) > MAX_OVERDUE_FOR_ELIGIBILITY;
    }
}
