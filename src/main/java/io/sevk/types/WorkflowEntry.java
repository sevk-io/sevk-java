package io.sevk.types;

public class WorkflowEntry {
    private WorkflowEntryMode mode;
    private String key;
    private String window;

    public WorkflowEntry mode(WorkflowEntryMode mode) {
        this.mode = mode;
        return this;
    }

    public WorkflowEntry key(String key) {
        this.key = key;
        return this;
    }

    public WorkflowEntry window(String window) {
        this.window = window;
        return this;
    }

    public WorkflowEntryMode getMode() {
        return mode;
    }

    public String getKey() {
        return key;
    }

    public String getWindow() {
        return window;
    }
}
