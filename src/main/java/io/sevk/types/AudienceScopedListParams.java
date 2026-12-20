package io.sevk.types;

public final class AudienceScopedListParams extends SearchableParams<AudienceScopedListParams> {
    private String audienceId;

    public AudienceScopedListParams audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public String getAudienceId() {
        return audienceId;
    }

    @Override
    protected AudienceScopedListParams self() {
        return this;
    }
}
