package io.sevk.types;

import java.util.List;

public class CreateSegmentRequest extends SegmentFields<CreateSegmentRequest> {
    private String audienceId;
    private String name;

    public CreateSegmentRequest() {
    }

    public CreateSegmentRequest(String audienceId, String name, List<SegmentRule> rules, LogicalOperator operator) {
        super(rules, operator);
        this.audienceId = audienceId;
        this.name = name;
    }

    public CreateSegmentRequest audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public CreateSegmentRequest name(String name) {
        this.name = name;
        return this;
    }

    @Override
    public CreateSegmentRequest rules(List<SegmentRule> rules) {
        return super.rules(rules);
    }

    @Override
    public CreateSegmentRequest operator(LogicalOperator operator) {
        return super.operator(operator);
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getName() {
        return name;
    }

    @Override
    protected CreateSegmentRequest self() {
        return this;
    }
}
