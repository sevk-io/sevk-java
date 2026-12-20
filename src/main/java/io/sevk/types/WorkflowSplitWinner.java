package io.sevk.types;

public class WorkflowSplitWinner {
    private WorkflowSplitMetric metric;
    private double sampleSize;

    private WorkflowSplitWinner() {
    }

    public WorkflowSplitWinner(WorkflowSplitMetric metric, double sampleSize) {
        this.metric = metric;
        this.sampleSize = sampleSize;
    }

    public WorkflowSplitMetric getMetric() {
        return metric;
    }

    public double getSampleSize() {
        return sampleSize;
    }
}
