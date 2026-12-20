package io.sevk.types;

import java.util.List;

public abstract class SegmentFields<T extends SegmentFields<T>> {
    private List<SegmentRule> rules;
    private LogicalOperator operator;
    private List<String> limitToTopics;
    private List<SegmentGroup> groups;

    protected SegmentFields() {
    }

    protected SegmentFields(List<SegmentRule> rules, LogicalOperator operator) {
        this.rules = rules;
        this.operator = operator;
    }

    protected abstract T self();

    protected T rules(List<SegmentRule> rules) {
        this.rules = rules;
        return self();
    }

    protected T operator(LogicalOperator operator) {
        this.operator = operator;
        return self();
    }

    public T limitToTopics(List<String> limitToTopics) {
        this.limitToTopics = limitToTopics;
        return self();
    }

    public T groups(List<SegmentGroup> groups) {
        this.groups = groups;
        return self();
    }

    public List<SegmentRule> getRules() {
        return rules;
    }

    public LogicalOperator getOperator() {
        return operator;
    }

    public List<String> getLimitToTopics() {
        return limitToTopics;
    }

    public List<SegmentGroup> getGroups() {
        return groups;
    }
}
