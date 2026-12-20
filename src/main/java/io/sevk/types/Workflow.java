package io.sevk.types;

import java.time.Instant;

public class Workflow extends WorkflowDefinition {
    private String id;
    private String projectId;
    private String name;
    private WorkflowStatus status;
    private boolean ignoreFrequencyLimit;
    private String audienceId;
    private String topicId;
    private String publishedVersionId;
    private Instant firstExecutionAt;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getName() {
        return name;
    }

    public WorkflowStatus getStatus() {
        return status;
    }

    public boolean isIgnoreFrequencyLimit() {
        return ignoreFrequencyLimit;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getTopicId() {
        return topicId;
    }

    public String getPublishedVersionId() {
        return publishedVersionId;
    }

    public Instant getFirstExecutionAt() {
        return firstExecutionAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
