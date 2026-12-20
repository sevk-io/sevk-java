package io.sevk.types;

import java.time.Instant;

public class InboundBlocklistEntry {
    private String id;
    private InboundBlocklistType type;
    private String value;
    private String reason;
    private String projectId;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public InboundBlocklistType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public String getReason() {
        return reason;
    }

    public String getProjectId() {
        return projectId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
