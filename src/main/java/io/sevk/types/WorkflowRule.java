package io.sevk.types;

import com.google.gson.annotations.JsonAdapter;

public class WorkflowRule {
    private String field;
    private WorkflowRuleOperator operator;
    @JsonAdapter(value = JsonValueAdapter.class, nullSafe = false)
    private Object value;
    private String groupId;
    private WorkflowLogicalOperator groupOperator;

    private WorkflowRule() {
    }

    public WorkflowRule(String field, WorkflowRuleOperator operator) {
        this.field = field;
        this.operator = operator;
    }

    public WorkflowRule value(Object value) {
        this.value = value;
        return this;
    }

    public WorkflowRule groupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public WorkflowRule groupOperator(WorkflowLogicalOperator groupOperator) {
        this.groupOperator = groupOperator;
        return this;
    }

    public String getField() {
        return field;
    }

    public WorkflowRuleOperator getOperator() {
        return operator;
    }

    public Object getValue() {
        return value;
    }

    public String getGroupId() {
        return groupId;
    }

    public WorkflowLogicalOperator getGroupOperator() {
        return groupOperator;
    }
}
