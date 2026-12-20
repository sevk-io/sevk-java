package io.sevk.types;

public class WorkflowSplitVariant {
    private String key;
    private double weight;

    private WorkflowSplitVariant() {
    }

    public WorkflowSplitVariant(String key, double weight) {
        this.key = key;
        this.weight = weight;
    }

    public String getKey() {
        return key;
    }

    public double getWeight() {
        return weight;
    }
}
