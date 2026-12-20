package io.sevk.types;

import java.util.List;

public class WorkflowRuleSet {
    private List<WorkflowRule> rules;
    private WorkflowLogicalOperator operator;
    private List<WorkflowRuleGroup> groups;

    public WorkflowRuleSet rules(List<WorkflowRule> rules) {
        this.rules = rules;
        return this;
    }

    public WorkflowRuleSet operator(WorkflowLogicalOperator operator) {
        this.operator = operator;
        return this;
    }

    public WorkflowRuleSet groups(List<WorkflowRuleGroup> groups) {
        this.groups = groups;
        return this;
    }

    public List<WorkflowRule> getRules() {
        return rules;
    }

    public WorkflowLogicalOperator getOperator() {
        return operator;
    }

    public List<WorkflowRuleGroup> getGroups() {
        return groups;
    }
}
