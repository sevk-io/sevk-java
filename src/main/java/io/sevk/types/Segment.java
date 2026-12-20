package io.sevk.types;

import java.time.Instant;
import java.util.List;

public class Segment {
    private String id;
    private String name;
    private List<SegmentRule> rules;
    private LogicalOperator operator;
    private List<String> limitToTopics;
    private List<SegmentGroup> groups;
    private String audienceId;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastRunAt;
    private Long lastRunCount;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<SegmentRule> getRules() {
        return rules;
    }

    public LogicalOperator getOperator() {
        return operator;
    }

    public List<String> getLimitToTopics() {
        return limitToTopics;
    }

    public List<SegmentGroup> getGroups() {
        return groups;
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

    public Instant getLastRunAt() {
        return lastRunAt;
    }

    public Long getLastRunCount() {
        return lastRunCount;
    }
}
