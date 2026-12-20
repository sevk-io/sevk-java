package io.sevk.types;

import java.time.Instant;

public abstract class InboundAllowance {
    private Integer monthlyEmailLimit;
    private int monthlyEmailsUsed;
    private Integer monthlyRemaining;
    private FreeAllowance freeEmails;
    private Instant resetAt;
    private Instant pausedAt;
    private String pausedReason;

    public Integer getMonthlyEmailLimit() {
        return monthlyEmailLimit;
    }

    public int getMonthlyEmailsUsed() {
        return monthlyEmailsUsed;
    }

    public Integer getMonthlyRemaining() {
        return monthlyRemaining;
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
