package io.sevk.types;

public final class ListContactsParams extends SubscriptionFilterParams<ListContactsParams> {
    private String externalId;
    private String excludeAudienceId;

    public ListContactsParams externalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    public ListContactsParams excludeAudienceId(String excludeAudienceId) {
        this.excludeAudienceId = excludeAudienceId;
        return this;
    }

    public String getExternalId() {
        return externalId;
    }

    public String getExcludeAudienceId() {
        return excludeAudienceId;
    }

    @Override
    protected ListContactsParams self() {
        return this;
    }
}
