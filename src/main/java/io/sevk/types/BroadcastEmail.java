package io.sevk.types;

import java.time.Instant;

public class BroadcastEmail {
    private String id;
    private String messageId;
    private String to;
    private String subject;
    private BroadcastEmailStatus status;
    private EmailType type;
    private Instant openedAt;
    private Instant clickedAt;
    private Instant unsubscribedAt;
    private Instant createdAt;
    private BroadcastEmailContact contact;

    public String getId() {
        return id;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getTo() {
        return to;
    }

    public String getSubject() {
        return subject;
    }

    public BroadcastEmailStatus getStatus() {
        return status;
    }

    public EmailType getType() {
        return type;
    }

    public Instant getOpenedAt() {
        return openedAt;
    }

    public Instant getClickedAt() {
        return clickedAt;
    }

    public Instant getUnsubscribedAt() {
        return unsubscribedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public BroadcastEmailContact getContact() {
        return contact;
    }
}
