package io.sevk.types;

import java.time.Instant;

public class BroadcastStatusCompletion {
    private Instant completedAt;
    private int sentCount;
    private int successRate;

    public Instant getCompletedAt() {
        return completedAt;
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getSuccessRate() {
        return successRate;
    }
}
