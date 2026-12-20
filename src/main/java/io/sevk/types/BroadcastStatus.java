package io.sevk.types;

import java.time.Instant;

public class BroadcastStatus {
    private String id;
    private String name;
    private BroadcastLifecycleStatus status;
    private int recipientCount;
    private int sentCount;
    private int failedCount;
    private int pendingCount;
    private Instant createdAt;
    private Instant sentAt;
    private Instant completedAt;
    private Instant scheduledAt;
    private String step;
    private String stepLabel;
    private Integer stepIndex;
    private Integer stepCount;
    private Double stepProgress;
    private BroadcastStatusWarning warning;
    private BroadcastStatusProgress progress;
    private BroadcastStatusSchedule schedule;
    private BroadcastStatusCompletion completion;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BroadcastLifecycleStatus getStatus() {
        return status;
    }

    public int getRecipientCount() {
        return recipientCount;
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public int getPendingCount() {
        return pendingCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getSentAt() {
        return sentAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public String getStep() {
        return step;
    }

    public String getStepLabel() {
        return stepLabel;
    }

    public Integer getStepIndex() {
        return stepIndex;
    }

    public Integer getStepCount() {
        return stepCount;
    }

    public Double getStepProgress() {
        return stepProgress;
    }

    public BroadcastStatusWarning getWarning() {
        return warning;
    }

    public BroadcastStatusProgress getProgress() {
        return progress;
    }

    public BroadcastStatusSchedule getSchedule() {
        return schedule;
    }

    public BroadcastStatusCompletion getCompletion() {
        return completion;
    }
}
