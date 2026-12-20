package io.sevk.types;

import java.util.List;
import java.util.Map;

public class WorkflowStats {
    private String workflowId;
    private Map<String, Integer> totals;
    private List<WorkflowStepStats> steps;

    public String getWorkflowId() {
        return workflowId;
    }

    public Map<String, Integer> getTotals() {
        return totals;
    }

    public List<WorkflowStepStats> getSteps() {
        return steps;
    }
}
