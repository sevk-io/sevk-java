package io.sevk.types;

import java.time.Instant;

public class ContactSummary {
    private String id;
    private String email;
    private String externalId;
    private boolean subscribed;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getExternalId() {
        return externalId;
    }

    public boolean isSubscribed() {
        return subscribed;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
