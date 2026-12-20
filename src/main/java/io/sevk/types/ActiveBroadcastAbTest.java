package io.sevk.types;

import java.time.Instant;

public class ActiveBroadcastAbTest {
    private AbTestStatus status;
    private Instant scheduledEvalAt;
    private int testPercent;

    public AbTestStatus getStatus() {
        return status;
    }

    public Instant getScheduledEvalAt() {
        return scheduledEvalAt;
    }

    public int getTestPercent() {
        return testPercent;
    }
}
