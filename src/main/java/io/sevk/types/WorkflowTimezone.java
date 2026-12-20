package io.sevk.types;

public class WorkflowTimezone {
    private String zone;
    private String field;

    public WorkflowTimezone zone(String zone) {
        this.zone = zone;
        return this;
    }

    public WorkflowTimezone field(String field) {
        this.field = field;
        return this;
    }

    public String getZone() {
        return zone;
    }

    public String getField() {
        return field;
    }
}
