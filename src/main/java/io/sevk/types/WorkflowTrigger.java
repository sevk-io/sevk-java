package io.sevk.types;

import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;

public class WorkflowTrigger {
    private WorkflowTriggerType type;
    private String eventName;
    private WorkflowRuleSet filter;
    private String segmentId;
    private WorkflowSegmentTransition transition;
    private String field;
    private String offset;
    private WorkflowDateRepeat repeat;
    private String time;
    @JsonAdapter(value = JsonValueAdapter.class, nullSafe = false)
    private JsonElement from;
    @JsonAdapter(value = JsonValueAdapter.class, nullSafe = false)
    private JsonElement to;

    private WorkflowTrigger() {
    }

    public WorkflowTrigger(WorkflowTriggerType type) {
        this.type = type;
    }

    public WorkflowTrigger eventName(String eventName) {
        this.eventName = eventName;
        return this;
    }

    public WorkflowTrigger filter(WorkflowRuleSet filter) {
        this.filter = filter;
        return this;
    }

    public WorkflowTrigger segmentId(String segmentId) {
        this.segmentId = segmentId;
        return this;
    }

    public WorkflowTrigger transition(WorkflowSegmentTransition transition) {
        this.transition = transition;
        return this;
    }

    public WorkflowTrigger field(String field) {
        this.field = field;
        return this;
    }

    public WorkflowTrigger offset(String offset) {
        this.offset = offset;
        return this;
    }

    public WorkflowTrigger repeat(WorkflowDateRepeat repeat) {
        this.repeat = repeat;
        return this;
    }

    public WorkflowTrigger time(String time) {
        this.time = time;
        return this;
    }

    public WorkflowTrigger from(JsonElement from) {
        this.from = from;
        return this;
    }

    public WorkflowTrigger to(JsonElement to) {
        this.to = to;
        return this;
    }

    public WorkflowTriggerType getType() {
        return type;
    }

    public String getEventName() {
        return eventName;
    }

    public WorkflowRuleSet getFilter() {
        return filter;
    }

    public String getSegmentId() {
        return segmentId;
    }

    public WorkflowSegmentTransition getTransition() {
        return transition;
    }

    public String getField() {
        return field;
    }

    public String getOffset() {
        return offset;
    }

    public WorkflowDateRepeat getRepeat() {
        return repeat;
    }

    public String getTime() {
        return time;
    }

    public JsonElement getFrom() {
        return from;
    }

    public JsonElement getTo() {
        return to;
    }
}
