package io.sevk.types;

public class WorkflowEdge {
    private String from;
    private String to;
    private String type;

    private WorkflowEdge() {
    }

    public WorkflowEdge(String from, String to, String type) {
        this.from = from;
        this.to = to;
        this.type = type;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getType() {
        return type;
    }
}
