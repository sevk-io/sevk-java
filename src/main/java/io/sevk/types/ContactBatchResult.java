package io.sevk.types;

import java.time.Instant;

public class ContactBatchResult {
    private String id;
    private String email;
    private String externalId;
    private Boolean subscribed;
    private Instant createdAt;
    private BatchItemError error;

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getExternalId() {
        return externalId;
    }

    public Boolean getSubscribed() {
        return subscribed;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public BatchItemError getError() {
        return error;
    }
}
