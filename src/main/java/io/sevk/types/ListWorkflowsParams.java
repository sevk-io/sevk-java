package io.sevk.types;

public final class ListWorkflowsParams extends SearchableParams<ListWorkflowsParams> {
    private WorkflowStatus status;

    public ListWorkflowsParams status(WorkflowStatus status) {
        this.status = status;
        return this;
    }

    public WorkflowStatus getStatus() {
        return status;
    }

    @Override
    protected ListWorkflowsParams self() {
        return this;
    }
}
