package io.sevk.types;

import java.time.Instant;

public class BroadcastAbTest {
    private String id;
    private String broadcastId;
    private Instant createdAt;
    private Instant updatedAt;
    private int testPercent;
    private int evalAfterMinutes;
    private AbTestMetric winnerMetric;
    private AbTestStatus status;
    private Instant scheduledEvalAt;
    private String winnerVariantId;
    private Instant evaluatedAt;

    public String getId() {
        return id;
    }

    public String getBroadcastId() {
        return broadcastId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public int getTestPercent() {
        return testPercent;
    }

    public int getEvalAfterMinutes() {
        return evalAfterMinutes;
    }

    public AbTestMetric getWinnerMetric() {
        return winnerMetric;
    }

    public AbTestStatus getStatus() {
        return status;
    }

    public Instant getScheduledEvalAt() {
        return scheduledEvalAt;
    }

    public String getWinnerVariantId() {
        return winnerVariantId;
    }

    public Instant getEvaluatedAt() {
        return evaluatedAt;
    }
}
