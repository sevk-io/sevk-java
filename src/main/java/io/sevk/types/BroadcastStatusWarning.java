package io.sevk.types;

public class BroadcastStatusWarning {
    private BroadcastStatusWarningType type;
    private String message;
    private int failedCount;

    public BroadcastStatusWarningType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public int getFailedCount() {
        return failedCount;
    }
}
