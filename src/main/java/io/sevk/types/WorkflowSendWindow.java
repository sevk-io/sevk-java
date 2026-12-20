package io.sevk.types;

import java.util.List;

public class WorkflowSendWindow {
    private List<WorkflowWeekday> days;
    private String start;
    private String end;

    public WorkflowSendWindow days(List<WorkflowWeekday> days) {
        this.days = days;
        return this;
    }

    public WorkflowSendWindow start(String start) {
        this.start = start;
        return this;
    }

    public WorkflowSendWindow end(String end) {
        this.end = end;
        return this;
    }

    public List<WorkflowWeekday> getDays() {
        return days;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }
}
