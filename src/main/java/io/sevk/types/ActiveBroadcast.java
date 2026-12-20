package io.sevk.types;

import java.time.Instant;

public class ActiveBroadcast {
    private String id;
    private String name;
    private BroadcastLifecycleStatus status;
    private int sentCount;
    private int failedCount;
    private int recipientCount;
    private Instant scheduledAt;
    private ActiveBroadcastAbTest abTest;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BroadcastLifecycleStatus getStatus() {
        return status;
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public int getRecipientCount() {
        return recipientCount;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public ActiveBroadcastAbTest getAbTest() {
        return abTest;
    }
}
