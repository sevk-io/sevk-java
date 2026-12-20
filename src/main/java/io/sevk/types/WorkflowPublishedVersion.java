package io.sevk.types;

import java.time.Instant;

public class WorkflowPublishedVersion extends WorkflowDefinition {
    private String id;
    private int number;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
