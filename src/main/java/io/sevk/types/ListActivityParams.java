package io.sevk.types;

import java.util.Arrays;
import java.util.List;

public final class ListActivityParams extends SearchableParams<ListActivityParams> {
    private ActivityType eventType;
    private List<ActivityAction> action;
    private String from;
    private String to;

    public ListActivityParams eventType(ActivityType eventType) {
        this.eventType = eventType;
        return this;
    }

    public ListActivityParams action(ActivityAction... action) {
        this.action = Arrays.asList(action);
        return this;
    }

    public ListActivityParams from(String from) {
        this.from = from;
        return this;
    }

    public ListActivityParams to(String to) {
        this.to = to;
        return this;
    }

    public ActivityType getEventType() {
        return eventType;
    }

    public List<ActivityAction> getAction() {
        return action;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    @Override
    protected ListActivityParams self() {
        return this;
    }
}
