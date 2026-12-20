package io.sevk.types;

public class SegmentRule {
    private String field;
    private SegmentRuleOperator operator;
    private Object value;
    private String groupId;
    private LogicalOperator groupOperator;

    public SegmentRule() {
    }

    public SegmentRule(String field, SegmentRuleOperator operator, Object value) {
        this.field = field;
        this.operator = operator;
        this.value = value;
    }

    public SegmentRule field(String field) {
        this.field = field;
        return this;
    }

    public SegmentRule operator(SegmentRuleOperator operator) {
        this.operator = operator;
        return this;
    }

    public SegmentRule value(Object value) {
        this.value = value;
        return this;
    }

    public SegmentRule groupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public SegmentRule groupOperator(LogicalOperator groupOperator) {
        this.groupOperator = groupOperator;
        return this;
    }

    public String getField() {
        return field;
    }

    public SegmentRuleOperator getOperator() {
        return operator;
    }

    public Object getValue() {
        return value;
    }

    public String getGroupId() {
        return groupId;
    }

    public LogicalOperator getGroupOperator() {
        return groupOperator;
    }
}
