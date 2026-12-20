package io.sevk.types;

public final class ListAudienceContactsParams extends SubscriptionFilterParams<ListAudienceContactsParams> {
    private String excludeTopicId;

    public ListAudienceContactsParams excludeTopicId(String excludeTopicId) {
        this.excludeTopicId = excludeTopicId;
        return this;
    }

    public String getExcludeTopicId() {
        return excludeTopicId;
    }

    @Override
    protected ListAudienceContactsParams self() {
        return this;
    }
}
