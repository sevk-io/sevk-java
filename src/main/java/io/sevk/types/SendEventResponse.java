package io.sevk.types;

import java.time.Instant;

public class SendEventResponse {
    private String id;
    private String name;
    private String contactId;
    private Instant occurredAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContactId() {
        return contactId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
