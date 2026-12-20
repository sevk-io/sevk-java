package io.sevk.types;

import com.google.gson.JsonElement;
import java.time.Instant;

public class WorkflowExecutionStep {
    private String id;
    private String executionId;
    private String stepKey;
    private String type;
    private WorkflowExecutionStepStatus status;
    private String skipReason;
    private int attemptCount;
    private Instant startedAt;
    private Instant completedAt;
    private JsonElement output;
    private String error;

    public String getId() {
        return id;
    }

    public String getExecutionId() {
        return executionId;
    }

    public String getStepKey() {
        return stepKey;
    }

    public String getType() {
        return type;
    }

    public WorkflowExecutionStepStatus getStatus() {
        return status;
    }

    public String getSkipReason() {
        return skipReason;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public JsonElement getOutput() {
        return output;
    }

    public String getError() {
        return error;
    }
}
