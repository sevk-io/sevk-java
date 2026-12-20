package io.sevk.types;

public class BroadcastSummary extends BroadcastBase {
    private String estimatedCost;
    private String actualCost;
    private long recipientCount;
    private long sentCount;
    private long failedCount;
    private long deliveredCount;
    private long openedCount;
    private long clickedCount;
    private long bouncedCount;
    private long complainedCount;
    private long unsubscribedCount;

    public String getEstimatedCost() {
        return estimatedCost;
    }

    public String getActualCost() {
        return actualCost;
    }

    public long getRecipientCount() {
        return recipientCount;
    }

    public long getSentCount() {
        return sentCount;
    }

    public long getFailedCount() {
        return failedCount;
    }

    public long getDeliveredCount() {
        return deliveredCount;
    }

    public long getOpenedCount() {
        return openedCount;
    }

    public long getClickedCount() {
        return clickedCount;
    }

    public long getBouncedCount() {
        return bouncedCount;
    }

    public long getComplainedCount() {
        return complainedCount;
    }

    public long getUnsubscribedCount() {
        return unsubscribedCount;
    }
}
