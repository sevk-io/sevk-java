package io.sevk.types;

import java.time.Instant;

public class OutboundQuota extends OutboundAllowance {
    private String projectId;
    private String emailPrice;
    private Instant createdAt;
    private Instant updatedAt;

    public String getProjectId() {
        return projectId;
    }

    public String getEmailPrice() {
        return emailPrice;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
