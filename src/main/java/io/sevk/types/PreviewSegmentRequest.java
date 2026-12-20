package io.sevk.types;

import java.util.List;

public class PreviewSegmentRequest extends SegmentFields<PreviewSegmentRequest> {
    private String audienceId;

    public PreviewSegmentRequest() {
    }

    public PreviewSegmentRequest(String audienceId, List<SegmentRule> rules, LogicalOperator operator) {
        super(rules, operator);
        this.audienceId = audienceId;
    }

    public PreviewSegmentRequest audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    @Override
    public PreviewSegmentRequest rules(List<SegmentRule> rules) {
        return super.rules(rules);
    }

    @Override
    public PreviewSegmentRequest operator(LogicalOperator operator) {
        return super.operator(operator);
    }

    public String getAudienceId() {
        return audienceId;
    }

    @Override
    protected PreviewSegmentRequest self() {
        return this;
    }
}
