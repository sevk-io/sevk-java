package io.sevk.types;

import java.time.Instant;

public class BroadcastVariant {
    private String id;
    private String broadcastId;
    private Instant createdAt;
    private Instant updatedAt;
    private String label;
    private String subject;
    private String body;
    private String senderName;
    private long recipientCount;
    private long sentCount;
    private long failedCount;
    private long deliveredCount;
    private long openedCount;
    private long clickedCount;
    private long bouncedCount;
    private long complainedCount;
    private long unsubscribedCount;
    private boolean isWinner;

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

    public String getLabel() {
        return label;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

    public String getSenderName() {
        return senderName;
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

    public boolean getIsWinner() {
        return isWinner;
    }
}
