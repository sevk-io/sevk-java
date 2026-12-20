package io.sevk.types;

import java.util.List;
import java.util.Map;

public abstract class WorkflowDefinition {
    private WorkflowEmailType emailType;
    private WorkflowTrigger trigger;
    private WorkflowEntry entry;
    private List<WorkflowExitRule> exitRules;
    private WorkflowTimezone timezone;
    private WorkflowSendWindow sendWindow;
    private List<WorkflowStep> steps;
    private List<WorkflowEdge> edges;
    private Map<String, WorkflowLayoutPosition> layout;

    public WorkflowEmailType getEmailType() {
        return emailType;
    }

    public WorkflowTrigger getTrigger() {
        return trigger;
    }

    public WorkflowEntry getEntry() {
        return entry;
    }

    public List<WorkflowExitRule> getExitRules() {
        return exitRules;
    }

    public WorkflowTimezone getTimezone() {
        return timezone;
    }

    public WorkflowSendWindow getSendWindow() {
        return sendWindow;
    }

    public List<WorkflowStep> getSteps() {
        return steps;
    }

    public List<WorkflowEdge> getEdges() {
        return edges;
    }

    public Map<String, WorkflowLayoutPosition> getLayout() {
        return layout;
    }
}
