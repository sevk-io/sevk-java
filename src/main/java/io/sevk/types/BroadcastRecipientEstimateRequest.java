package io.sevk.types;

public class BroadcastRecipientEstimateRequest {
    private final BroadcastTargetType targetType;
    private final String audienceId;
    private final String topicId;
    private final String segmentId;

    private BroadcastRecipientEstimateRequest(
        BroadcastTargetType targetType, String audienceId, String topicId, String segmentId) {
        this.targetType = targetType;
        this.audienceId = audienceId;
        this.topicId = topicId;
        this.segmentId = segmentId;
    }

    /** Targets every subscribed contact. */
    public static BroadcastRecipientEstimateRequest all() {
        return new BroadcastRecipientEstimateRequest(BroadcastTargetType.ALL, null, null, null);
    }

    /** Targets an audience. */
    public static BroadcastRecipientEstimateRequest audience(String audienceId) {
        return new BroadcastRecipientEstimateRequest(BroadcastTargetType.AUDIENCE, audienceId, null, null);
    }

    /** Targets a topic. */
    public static BroadcastRecipientEstimateRequest topic(String topicId) {
        return new BroadcastRecipientEstimateRequest(BroadcastTargetType.TOPIC, null, topicId, null);
    }

    /** Targets a segment. */
    public static BroadcastRecipientEstimateRequest segment(String segmentId) {
        return new BroadcastRecipientEstimateRequest(BroadcastTargetType.SEGMENT, null, null, segmentId);
    }

    /** Narrows the estimate to an audience. */
    public BroadcastRecipientEstimateRequest audienceId(String audienceId) {
        return new BroadcastRecipientEstimateRequest(targetType, audienceId, topicId, segmentId);
    }

    /** Narrows the estimate to a topic. */
    public BroadcastRecipientEstimateRequest topicId(String topicId) {
        return new BroadcastRecipientEstimateRequest(targetType, audienceId, topicId, segmentId);
    }

    /** Narrows the estimate to a segment. */
    public BroadcastRecipientEstimateRequest segmentId(String segmentId) {
        return new BroadcastRecipientEstimateRequest(targetType, audienceId, topicId, segmentId);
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
}
