package io.sevk.types;

import java.time.Instant;

public class InboundRoute {
    private String id;
    private String name;
    private String pattern;
    private String target;
    private int priority;
    private boolean enabled;
    private String projectId;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPattern() {
        return pattern;
    }

    public String getTarget() {
        return target;
    }

    public int getPriority() {
        return priority;
    }

    public boolean getEnabled() {
        return enabled;
    }

    public String getProjectId() {
        return projectId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
