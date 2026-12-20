package io.sevk.types;

public final class ListWorkflowExecutionsParams extends PaginatedParams<ListWorkflowExecutionsParams> {
    private WorkflowExecutionStatus status;

    public ListWorkflowExecutionsParams status(WorkflowExecutionStatus status) {
        this.status = status;
        return this;
    }

    public WorkflowExecutionStatus getStatus() {
        return status;
    }

    @Override
    protected ListWorkflowExecutionsParams self() {
        return this;
    }
}
