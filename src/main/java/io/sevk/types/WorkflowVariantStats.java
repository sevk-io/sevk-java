package io.sevk.types;

import java.util.Map;

public class WorkflowVariantStats {
    private String variant;
    private Map<String, Integer> metrics;

    public String getVariant() {
        return variant;
    }

    public Map<String, Integer> getMetrics() {
        return metrics;
    }
}
