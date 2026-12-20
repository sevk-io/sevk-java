package io.sevk.types;

public class SegmentGroup {
    private String id;
    private LogicalOperator operator;

    public SegmentGroup() {
    }

    public SegmentGroup(String id, LogicalOperator operator) {
        this.id = id;
        this.operator = operator;
    }

    public SegmentGroup id(String id) {
        this.id = id;
        return this;
    }

    public SegmentGroup operator(LogicalOperator operator) {
        this.operator = operator;
        return this;
    }

    public String getId() {
        return id;
    }

    public LogicalOperator getOperator() {
        return operator;
    }
}
