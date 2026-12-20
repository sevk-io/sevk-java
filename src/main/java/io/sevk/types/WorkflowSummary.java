package io.sevk.types;

public class WorkflowSummary extends Workflow {
    private int blockedExecutionCount;
    private WorkflowEmailType publishedEmailType;

    public int getBlockedExecutionCount() {
        return blockedExecutionCount;
    }

    public WorkflowEmailType getPublishedEmailType() {
        return publishedEmailType;
    }
}
