package io.sevk.types;

public final class InboundStatsParams {
    private String domainId;

    public InboundStatsParams domainId(String domainId) {
        this.domainId = domainId;
        return this;
    }

    public String getDomainId() {
        return domainId;
    }
}
