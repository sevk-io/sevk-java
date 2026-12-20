package io.sevk.types;

import java.time.Instant;

public abstract class InboundEmailBase {
    private String id;
    private String messageId;
    private String from;
    private String to;
    private String subject;
    private InboundEmailStatus status;
    private boolean isSpam;
    private boolean isVirus;
    private Double spamScore;
    private long rawSize;
    private String domainId;
    private String replyToEmailId;
    private String replyToBroadcastId;
    private Instant receivedAt;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public InboundEmailStatus getStatus() {
        return status;
    }

    public boolean getIsSpam() {
        return isSpam;
    }

    public boolean getIsVirus() {
        return isVirus;
    }

    public Double getSpamScore() {
        return spamScore;
    }

    public long getRawSize() {
        return rawSize;
    }

    public String getDomainId() {
        return domainId;
    }

    public String getReplyToEmailId() {
        return replyToEmailId;
    }

    public String getReplyToBroadcastId() {
        return replyToBroadcastId;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
