package io.sevk.types;

public class WorkflowStep {
    private String key;
    private WorkflowStepType type;
    private WorkflowStepConfig config;

    private WorkflowStep() {
    }

    public WorkflowStep(String key, WorkflowStepType type) {
        this.key = key;
        this.type = type;
    }

    public WorkflowStep config(WorkflowStepConfig config) {
        this.config = config;
        return this;
    }

    public String getKey() {
        return key;
    }

    public WorkflowStepType getType() {
        return type;
    }

    public WorkflowStepConfig getConfig() {
        return config;
    }
}
