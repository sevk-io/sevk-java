package io.sevk.types;

public class WorkflowExitRule {
    private String eventName;
    private WorkflowRuleSet filter;
    private String match;

    public WorkflowExitRule eventName(String eventName) {
        this.eventName = eventName;
        return this;
    }

    public WorkflowExitRule filter(WorkflowRuleSet filter) {
        this.filter = filter;
        return this;
    }

    public WorkflowExitRule match(String match) {
        this.match = match;
        return this;
    }

    public String getEventName() {
        return eventName;
    }

    public WorkflowRuleSet getFilter() {
        return filter;
    }

    public String getMatch() {
        return match;
    }
}
