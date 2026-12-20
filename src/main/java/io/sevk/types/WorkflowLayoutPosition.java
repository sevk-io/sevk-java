package io.sevk.types;

public class WorkflowLayoutPosition {
    private double x;
    private double y;

    private WorkflowLayoutPosition() {
    }

    public WorkflowLayoutPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
