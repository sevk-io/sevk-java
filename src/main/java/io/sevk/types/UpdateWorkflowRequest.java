package io.sevk.types;

public class UpdateWorkflowRequest extends WorkflowFields<UpdateWorkflowRequest> {
    private String expectedUpdatedAt;

    @Override
    public UpdateWorkflowRequest name(String name) {
        return super.name(name);
    }

    @Override
    public UpdateWorkflowRequest trigger(WorkflowTrigger trigger) {
        return super.trigger(trigger);
    }

    public UpdateWorkflowRequest expectedUpdatedAt(String expectedUpdatedAt) {
        this.expectedUpdatedAt = expectedUpdatedAt;
        return this;
    }

    public String getExpectedUpdatedAt() {
        return expectedUpdatedAt;
    }

    @Override
    protected UpdateWorkflowRequest self() {
        return this;
    }
}
