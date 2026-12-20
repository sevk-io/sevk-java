package io.sevk.types;

import java.time.Instant;

public abstract class OutboundAllowance {
    private Integer monthlyEmailLimit;
    private Integer adminMonthlyEmailLimit;
    private Integer effectiveMonthlyEmailLimit;
    private int monthlyEmailsUsed;
    private int limitEmailsUsed;
    private Integer monthlyRemaining;
    private Integer rateLimit;
    private FreeAllowance freeEmails;
    private Instant resetAt;
    private Instant pausedAt;
    private String pausedReason;

    public Integer getMonthlyEmailLimit() {
        return monthlyEmailLimit;
    }

    public Integer getAdminMonthlyEmailLimit() {
        return adminMonthlyEmailLimit;
    }

    public Integer getEffectiveMonthlyEmailLimit() {
        return effectiveMonthlyEmailLimit;
    }

    public int getMonthlyEmailsUsed() {
        return monthlyEmailsUsed;
    }

    public int getLimitEmailsUsed() {
        return limitEmailsUsed;
    }

    public Integer getMonthlyRemaining() {
        return monthlyRemaining;
    }

    public Integer getRateLimit() {
        return rateLimit;
    }

    public FreeAllowance getFreeEmails() {
        return freeEmails;
    }

    public Instant getResetAt() {
        return resetAt;
    }

    public Instant getPausedAt() {
        return pausedAt;
    }

    public String getPausedReason() {
        return pausedReason;
    }
}
