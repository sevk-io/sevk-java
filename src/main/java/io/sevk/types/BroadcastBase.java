package io.sevk.types;

import java.time.Instant;

public class BroadcastBase {
    private String id;
    private String name;
    private String subject;
    private String body;
    private ContentStyle style;
    private BroadcastLifecycleStatus status;
    private BroadcastTargetType targetType;
    private String audienceId;
    private String topicId;
    private String segmentId;
    private String email;
    private String senderName;
    private String replyTo;
    private boolean replyToInbound;
    private String domainId;
    private Instant scheduledAt;
    private Instant sentAt;
    private Instant completedAt;
    private String projectId;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant deliveredAt;
    private boolean includeListUnsubscribeHeader;
    private Boolean openTracking;
    private Boolean clickTracking;
    private BroadcastAudienceRef audience;
    private BroadcastTopicRef topic;
    private BroadcastSegmentRef segment;
    private BroadcastDomainRef domain;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

    public ContentStyle getStyle() {
        return style;
    }

    public BroadcastLifecycleStatus getStatus() {
        return status;
    }

    public BroadcastTargetType getTargetType() {
        return targetType;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getTopicId() {
        return topicId;
    }

    public String getSegmentId() {
        return segmentId;
    }

    public String getEmail() {
        return email;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReplyTo() {
        return replyTo;
    }

    public boolean getReplyToInbound() {
        return replyToInbound;
    }

    public String getDomainId() {
        return domainId;
    }

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public Instant getSentAt() {
        return sentAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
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

    public Instant getDeliveredAt() {
        return deliveredAt;
    }

    public boolean getIncludeListUnsubscribeHeader() {
        return includeListUnsubscribeHeader;
    }

    public Boolean getOpenTracking() {
        return openTracking;
    }

    public Boolean getClickTracking() {
        return clickTracking;
    }

    public BroadcastAudienceRef getAudience() {
        return audience;
    }

    public BroadcastTopicRef getTopic() {
        return topic;
    }

    public BroadcastSegmentRef getSegment() {
        return segment;
    }

    public BroadcastDomainRef getDomain() {
        return domain;
    }
}
