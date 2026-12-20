package io.sevk.types;

import java.time.Instant;
import java.util.List;

public class Webhook {
    private String id;
    private String url;
    private List<WebhookEventType> events;
    private boolean enabled;
    private boolean hasSecret;
    private int failureCount;
    private Instant lastFailureAt;
    private Instant lastDeliveryAt;
    private Instant disabledAt;
    private Instant createdAt;
    private Instant updatedAt;
    private String projectId;

    public String getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public List<WebhookEventType> getEvents() {
        return events;
    }

    public boolean getEnabled() {
        return enabled;
    }

    public boolean isHasSecret() {
        return hasSecret;
    }

    public int getFailureCount() {
        return failureCount;
    }

    public Instant getLastFailureAt() {
        return lastFailureAt;
    }

    public Instant getLastDeliveryAt() {
        return lastDeliveryAt;
    }

    public Instant getDisabledAt() {
        return disabledAt;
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
