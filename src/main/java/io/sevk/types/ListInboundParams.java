package io.sevk.types;

public final class ListInboundParams extends SearchableParams<ListInboundParams> {
    private InboundEmailStatus status;
    private String domainId;
    private String broadcastId;
    private Boolean isSpam;
    private Boolean isVirus;

    public ListInboundParams status(InboundEmailStatus status) {
        this.status = status;
        return this;
    }

    public ListInboundParams domainId(String domainId) {
        this.domainId = domainId;
        return this;
    }

    public ListInboundParams broadcastId(String broadcastId) {
        this.broadcastId = broadcastId;
        return this;
    }

    public ListInboundParams isSpam(Boolean isSpam) {
        this.isSpam = isSpam;
        return this;
    }

    public ListInboundParams isVirus(Boolean isVirus) {
        this.isVirus = isVirus;
        return this;
    }

    public InboundEmailStatus getStatus() {
        return status;
    }

    public String getDomainId() {
        return domainId;
    }

    public String getBroadcastId() {
        return broadcastId;
    }

    public Boolean getIsSpam() {
        return isSpam;
    }

    public Boolean getIsVirus() {
        return isVirus;
    }

    @Override
    protected ListInboundParams self() {
        return this;
    }
}
