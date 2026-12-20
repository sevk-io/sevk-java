package io.sevk.types;

import java.util.List;

public class WorkflowExecutionDetail extends WorkflowExecution {
    private List<WorkflowExecutionStep> steps;

    public List<WorkflowExecutionStep> getSteps() {
        return steps;
    }
}
