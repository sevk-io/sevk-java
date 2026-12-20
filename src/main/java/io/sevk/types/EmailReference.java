package io.sevk.types;

import java.time.Instant;

public class EmailReference {
    private String id;
    private String messageId;
    private String subject;
    private String to;
    private String from;
    private EmailStatus status;
    private Instant createdAt;
    private String broadcastId;
    private String contactId;

    public String getId() {
        return id;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getSubject() {
        return subject;
    }

    public String getTo() {
        return to;
    }

    public String getFrom() {
        return from;
    }

    public EmailStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getBroadcastId() {
        return broadcastId;
    }

    public String getContactId() {
        return contactId;
    }
}
