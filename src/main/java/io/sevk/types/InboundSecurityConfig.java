package io.sevk.types;

import java.time.Instant;
import java.util.List;

public class InboundSecurityConfig {
    private String id;
    private String domainId;
    private boolean dmarcStrict;
    private boolean spfRequired;
    private Double spamThreshold;
    private boolean catchAllEnabled;
    private List<String> acceptedRecipients;
    private long maxAttachmentSize;
    private List<String> allowedMimeTypes;
    private Instant createdAt;
    private Instant updatedAt;
    private InboundSecurityConfigPlatform platform;

    public String getId() {
        return id;
    }

    public String getDomainId() {
        return domainId;
    }

    public boolean getDmarcStrict() {
        return dmarcStrict;
    }

    public boolean getSpfRequired() {
        return spfRequired;
    }

    public Double getSpamThreshold() {
        return spamThreshold;
    }

    public boolean getCatchAllEnabled() {
        return catchAllEnabled;
    }

    public List<String> getAcceptedRecipients() {
        return acceptedRecipients;
    }

    public long getMaxAttachmentSize() {
        return maxAttachmentSize;
    }

    public List<String> getAllowedMimeTypes() {
        return allowedMimeTypes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public InboundSecurityConfigPlatform getPlatform() {
        return platform;
    }
}
