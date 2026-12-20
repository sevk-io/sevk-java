package io.sevk.types;

import java.time.Instant;
import java.util.Map;

public class WorkflowExecution {
    private String id;
    private String workflowId;
    private String workflowVersionId;
    private String contactId;
    private String contactEmail;
    private String triggerEventId;
    private WorkflowExecutionStatus status;
    private String currentStepKey;
    private Instant resumeAt;
    private String waitEventName;
    private String pendingEdge;
    private String entryKey;
    private boolean isTest;
    private Map<String, Object> context;
    private int depth;
    private String blockedReason;
    private Instant blockedAt;
    private String exitReason;
    private String error;
    private Instant startedAt;
    private Instant completedAt;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public String getWorkflowVersionId() {
        return workflowVersionId;
    }

    public String getContactId() {
        return contactId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getTriggerEventId() {
        return triggerEventId;
    }

    public WorkflowExecutionStatus getStatus() {
        return status;
    }

    public String getCurrentStepKey() {
        return currentStepKey;
    }

    public Instant getResumeAt() {
        return resumeAt;
    }

    public String getWaitEventName() {
        return waitEventName;
    }

    public String getPendingEdge() {
        return pendingEdge;
    }

    public String getEntryKey() {
        return entryKey;
    }

    public boolean isIsTest() {
        return isTest;
    }

    public Map<String, Object> getContext() {
        return context;
    }

    public int getDepth() {
        return depth;
    }

    public String getBlockedReason() {
        return blockedReason;
    }

    public Instant getBlockedAt() {
        return blockedAt;
    }

    public String getExitReason() {
        return exitReason;
    }

    public String getError() {
        return error;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
