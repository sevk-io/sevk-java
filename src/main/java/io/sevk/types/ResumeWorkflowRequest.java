package io.sevk.types;

public class ResumeWorkflowRequest {
    private WorkflowPendingAction pending;

    public ResumeWorkflowRequest(WorkflowPendingAction pending) {
        this.pending = pending;
    }

    public WorkflowPendingAction getPending() {
        return pending;
    }
}
