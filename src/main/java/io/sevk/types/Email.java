package io.sevk.types;

import java.time.Instant;

public class Email extends EmailReference {
    private String providerMessageId;
    private String html;
    private String text;
    private EmailType type;
    private String userAgent;
    private Instant openedAt;
    private Instant clickedAt;
    private Instant unsubscribedAt;
    private Instant scheduledAt;
    private Instant cancelledAt;
    private String projectId;
    private String broadcastVariantId;
    private String workflowId;
    private String workflowExecutionId;
    private String workflowStepKey;
    private Instant updatedAt;

    public String getProviderMessageId() {
        return providerMessageId;
    }

    public String getHtml() {
        return html;
    }

    public String getText() {
        return text;
    }

    public EmailType getType() {
        return type;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public Instant getOpenedAt() {
        return openedAt;
    }

    public Instant getClickedAt() {
        return clickedAt;
    }

    public Instant getUnsubscribedAt() {
        return unsubscribedAt;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public Instant getCancelledAt() {
        return cancelledAt;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getBroadcastVariantId() {
        return broadcastVariantId;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public String getWorkflowExecutionId() {
        return workflowExecutionId;
    }

    public String getWorkflowStepKey() {
        return workflowStepKey;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
