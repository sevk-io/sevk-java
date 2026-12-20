package io.sevk.types;

public class WorkflowRuleGroup {
    private String id;
    private WorkflowLogicalOperator operator;

    private WorkflowRuleGroup() {
    }

    public WorkflowRuleGroup(String id, WorkflowLogicalOperator operator) {
        this.id = id;
        this.operator = operator;
    }

    public String getId() {
        return id;
    }

    public WorkflowLogicalOperator getOperator() {
        return operator;
    }
}
