package io.sevk.types;

import java.time.Instant;

public class AudienceMutationResponse {
    private String id;
    private String name;
    private String description;
    private AudienceVisibility visibility;
    private String projectId;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public AudienceVisibility getVisibility() {
        return visibility;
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
