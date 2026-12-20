package io.sevk.types;

public class EventOutcome {
    private String workflowId;
    private String workflowName;
    private String executionId;
    private String outcome;

    public String getWorkflowId() {
        return workflowId;
    }

    public String getWorkflowName() {
        return workflowName;
    }

    public String getExecutionId() {
        return executionId;
    }

    public String getOutcome() {
        return outcome;
    }
}
