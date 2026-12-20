package io.sevk.types;

import java.time.Instant;

public class InboundQuota extends InboundAllowance {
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
