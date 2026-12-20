package io.sevk.types;

public class DuplicateWorkflowRequest {
    private String name;

    public DuplicateWorkflowRequest name(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return name;
    }
}
