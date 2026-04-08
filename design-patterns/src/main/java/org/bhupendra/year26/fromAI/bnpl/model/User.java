package org.bhupendra.year26.fromAI.bnpl.model;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
public class User {
    /** Credit score in range 300-850; used for eligibility and spending limit. */
    public static final int MIN_CREDIT_SCORE = 300;
    public static final int MAX_CREDIT_SCORE = 850;
    /** Minimum score required to be eligible for BNPL. */
    public static final int MIN_ELIGIBLE_SCORE = 600;

    private final String userId;
    private final String name;
    private final String email;
    private BigDecimal creditLimit;
    private BigDecimal usedCredit;
    private int creditScore;
    private Instant lastScoreUpdate;

    public User(String userId, String name, String email, BigDecimal creditLimit, int creditScore) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.creditLimit = creditLimit;
        this.usedCredit = BigDecimal.ZERO;
        this.creditScore = clampScore(creditScore);
        this.lastScoreUpdate = Instant.now();
    }

    private static int clampScore(int score) {
        return Math.max(MIN_CREDIT_SCORE, Math.min(MAX_CREDIT_SCORE, score));
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = clampScore(creditScore);
        this.lastScoreUpdate = Instant.now();
    }

    public void setCreditLimit(BigDecimal creditLimit) {
        this.creditLimit = creditLimit;
    }

    public BigDecimal getAvailableCredit() {
        return creditLimit.subtract(usedCredit);
    }

    public void useCredit(BigDecimal amount) {
        this.usedCredit = this.usedCredit.add(amount);
    }

    public void releaseCredit(BigDecimal amount) {
        this.usedCredit = this.usedCredit.subtract(amount);
    }
}
