package io.sevk.types;

public class CreateWorkflowRequest extends WorkflowFields<CreateWorkflowRequest> {
    public CreateWorkflowRequest(String name, WorkflowTrigger trigger) {
        super(name, trigger);
    }

    @Override
    protected CreateWorkflowRequest self() {
        return this;
    }
}
