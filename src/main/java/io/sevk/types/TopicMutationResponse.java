package io.sevk.types;

import java.time.Instant;

public class TopicMutationResponse {
    private String id;
    private String name;
    private String description;
    private String audienceId;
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

    public String getAudienceId() {
        return audienceId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
