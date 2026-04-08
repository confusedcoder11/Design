package org.bhupendra.year26.fromAI.bnpl.service;

import org.bhupendra.year26.fromAI.bnpl.model.User;
import org.bhupendra.year26.fromAI.bnpl.repository.UserRepository;
import org.bhupendra.year26.fromAI.bnpl.strategy.SpendingLimitCalculator;

import java.math.BigDecimal;
import java.util.UUID;

public class UserService {
    private final UserRepository userRepository;
    private final CreditScoreService creditScoreService;
    private final SpendingLimitCalculator spendingLimitCalculator;

    public UserService(UserRepository userRepository, CreditScoreService creditScoreService,
                       SpendingLimitCalculator spendingLimitCalculator) {
        this.userRepository = userRepository;
        this.creditScoreService = creditScoreService;
        this.spendingLimitCalculator = spendingLimitCalculator;
    }

    /**
     * Register user. If creditLimit is null, it is computed from initial credit score.
     * If initialScore is null, default new-user score is used.
     */
    public User register(String name, String email, BigDecimal creditLimit, Integer initialScore) {
        String userId = "U-" + UUID.randomUUID().toString().substring(0, 8);
        int score = initialScore != null ? initialScore : creditScoreService.getInitialCreditScore();
        BigDecimal limit = creditLimit != null && creditLimit.compareTo(BigDecimal.ZERO) > 0
            ? creditLimit : BigDecimal.ZERO;
        User user = new User(userId, name, email, limit, score);
        if (limit.compareTo(BigDecimal.ZERO) <= 0) {
            BigDecimal computed = spendingLimitCalculator.calculateLimit(user);
            user.setCreditLimit(computed);
        }
        userRepository.save(user);
        return user;
    }

    /** Register with explicit credit limit (score set to default). */
    public User register(String name, String email, BigDecimal creditLimit) {
        return register(name, email, creditLimit, null);
    }

    public User getById(String userId) {
        User user = userRepository.getById(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return user;
    }

    public BigDecimal getAvailableCredit(String userId) {
        return getById(userId).getAvailableCredit();
    }

    public boolean isEligibleForAmount(String userId, BigDecimal amount) {
        return getById(userId).getAvailableCredit().compareTo(amount) >= 0;
    }
}
