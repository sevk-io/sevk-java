package io.sevk.types;

import java.time.Instant;

public class DomainSummary {
    private String id;
    private String domain;
    private String email;
    private String senderName;
    private String region;
    private boolean verified;
    private boolean clickTracking;
    private boolean openTracking;
    private TlsPolicy tlsPolicy;
    private boolean inboundEnabled;
    private boolean inboundVerified;
    private String inboundPrefix;
    private Instant createdAt;
    private Instant updatedAt;
    private String projectId;

    public String getId() {
        return id;
    }

    public String getDomain() {
        return domain;
    }

    public String getEmail() {
        return email;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getRegion() {
        return region;
    }

    public boolean getVerified() {
        return verified;
    }

    public boolean getClickTracking() {
        return clickTracking;
    }

    public boolean getOpenTracking() {
        return openTracking;
    }

    public TlsPolicy getTlsPolicy() {
        return tlsPolicy;
    }

    public boolean getInboundEnabled() {
        return inboundEnabled;
    }

    public boolean getInboundVerified() {
        return inboundVerified;
    }

    public String getInboundPrefix() {
        return inboundPrefix;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public String getProjectId() {
        return projectId;
    }
}
