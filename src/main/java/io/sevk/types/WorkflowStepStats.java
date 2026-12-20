package io.sevk.types;

import java.util.List;
import java.util.Map;

public class WorkflowStepStats {
    private String stepKey;
    private Map<String, Integer> metrics;
    private List<WorkflowVariantStats> variants;
    private String winner;

    public String getStepKey() {
        return stepKey;
    }

    public Map<String, Integer> getMetrics() {
        return metrics;
    }

    public List<WorkflowVariantStats> getVariants() {
        return variants;
    }

    public String getWinner() {
        return winner;
    }
}
