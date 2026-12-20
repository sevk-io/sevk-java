package io.sevk.types;

public class BroadcastStatusProgress {
    private int percentage;
    private int sentCount;
    private int recipientCount;
    private int pendingCount;
    private Long estimatedTimeRemainingMs;

    public int getPercentage() {
        return percentage;
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getRecipientCount() {
        return recipientCount;
    }

    public int getPendingCount() {
        return pendingCount;
    }

    public Long getEstimatedTimeRemainingMs() {
        return estimatedTimeRemainingMs;
    }
}
