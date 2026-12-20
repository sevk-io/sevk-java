package io.sevk.types;

import java.util.List;

public abstract class BroadcastFields<T extends BroadcastFields<T>> {
    private String name;
    private String subject;
    private String body;
    private ContentStyle style;
    private BroadcastTargetType targetType;
    private String audienceId;
    private String topicId;
    private String segmentId;
    private String senderName;
    private String email;
    private String replyTo;
    private Boolean replyToInbound;
    private String domainId;
    private String scheduledAt;
    private Boolean includeListUnsubscribeHeader;
    private Boolean openTracking;
    private Boolean clickTracking;
    private List<VariantInput> variants;
    private AbTestConfigInput abTest;
    private transient boolean audienceIdSet;
    private transient boolean topicIdSet;
    private transient boolean segmentIdSet;
    private transient boolean replyToSet;
    private transient boolean scheduledAtSet;
    private transient boolean openTrackingSet;
    private transient boolean clickTrackingSet;
    private transient boolean variantsSet;
    private transient boolean abTestSet;

    protected BroadcastFields() {
    }

    protected BroadcastFields(String name, String subject, String senderName, String domainId) {
        this.name = name;
        this.subject = subject;
        this.senderName = senderName;
        this.domainId = domainId;
    }

    protected abstract T self();

    protected T name(String name) {
        this.name = name;
        return self();
    }

    protected T subject(String subject) {
        this.subject = subject;
        return self();
    }

    public T body(String body) {
        this.body = body;
        return self();
    }

    public T style(ContentStyle style) {
        this.style = style;
        return self();
    }

    public T targetType(BroadcastTargetType targetType) {
        this.targetType = targetType;
        return self();
    }

    public T audienceId(String audienceId) {
        this.audienceId = audienceId;
        this.audienceIdSet = true;
        return self();
    }

    public T topicId(String topicId) {
        this.topicId = topicId;
        this.topicIdSet = true;
        return self();
    }

    public T segmentId(String segmentId) {
        this.segmentId = segmentId;
        this.segmentIdSet = true;
        return self();
    }

    protected T senderName(String senderName) {
        this.senderName = senderName;
        return self();
    }

    public T email(String email) {
        this.email = email;
        return self();
    }

    public T replyTo(String replyTo) {
        this.replyTo = replyTo;
        this.replyToSet = true;
        return self();
    }

    public T replyToInbound(Boolean replyToInbound) {
        this.replyToInbound = replyToInbound;
        return self();
    }

    protected T domainId(String domainId) {
        this.domainId = domainId;
        return self();
    }

    public T scheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        this.scheduledAtSet = true;
        return self();
    }

    public T includeListUnsubscribeHeader(Boolean v) {
        this.includeListUnsubscribeHeader = v;
        return self();
    }

    public T openTracking(Boolean openTracking) {
        this.openTracking = openTracking;
        this.openTrackingSet = true;
        return self();
    }

    public T clickTracking(Boolean clickTracking) {
        this.clickTracking = clickTracking;
        this.clickTrackingSet = true;
        return self();
    }

    public T variants(List<VariantInput> variants) {
        this.variants = variants;
        this.variantsSet = true;
        return self();
    }

    public T abTest(AbTestConfigInput abTest) {
        this.abTest = abTest;
        this.abTestSet = true;
        return self();
    }

    public boolean isAudienceIdSet() {
        return audienceIdSet;
    }

    public boolean isTopicIdSet() {
        return topicIdSet;
    }

    public boolean isSegmentIdSet() {
        return segmentIdSet;
    }

    public boolean isReplyToSet() {
        return replyToSet;
    }

    public boolean isScheduledAtSet() {
        return scheduledAtSet;
    }

    public boolean isOpenTrackingSet() {
        return openTrackingSet;
    }

    public boolean isClickTrackingSet() {
        return clickTrackingSet;
    }

    public boolean isVariantsSet() {
        return variantsSet;
    }

    public boolean isAbTestSet() {
        return abTestSet;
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

    public String getSenderName() {
        return senderName;
    }

    public String getEmail() {
        return email;
    }

    public String getReplyTo() {
        return replyTo;
    }

    public Boolean getReplyToInbound() {
        return replyToInbound;
    }

    public String getDomainId() {
        return domainId;
    }

    public String getScheduledAt() {
        return scheduledAt;
    }

    public Boolean getIncludeListUnsubscribeHeader() {
        return includeListUnsubscribeHeader;
    }

    public Boolean getOpenTracking() {
        return openTracking;
    }

    public Boolean getClickTracking() {
        return clickTracking;
    }

    public List<VariantInput> getVariants() {
        return variants;
    }

    public AbTestConfigInput getAbTest() {
        return abTest;
    }
}
