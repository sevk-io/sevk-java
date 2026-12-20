package io.sevk.types;

import java.util.List;

public class UpdateSegmentRequest extends SegmentFields<UpdateSegmentRequest> {
    private String name;
    private Boolean triggerWorkflows;

    public UpdateSegmentRequest name(String name) {
        this.name = name;
        return this;
    }

    @Override
    public UpdateSegmentRequest rules(List<SegmentRule> rules) {
        return super.rules(rules);
    }

    @Override
    public UpdateSegmentRequest operator(LogicalOperator operator) {
        return super.operator(operator);
    }

    public UpdateSegmentRequest triggerWorkflows(Boolean triggerWorkflows) {
        this.triggerWorkflows = triggerWorkflows;
        return this;
    }

    public String getName() {
        return name;
    }

    public Boolean getTriggerWorkflows() {
        return triggerWorkflows;
    }

    @Override
    protected UpdateSegmentRequest self() {
        return this;
    }
}
