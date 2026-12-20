package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.OutboundQuota;
import io.sevk.types.UpdateOutboundQuotaRequest;

public class Outbound {
    private final SevkClient client;

    public Outbound(SevkClient client) {
        this.client = client;
    }

    /** Gets the outbound quota. */
    public OutboundQuota getQuota() {
        return client.get("/outbound-settings/quota", OutboundQuota.class);
    }

    /** Sets the outbound monthly limit. */
    public OutboundQuota updateQuota(UpdateOutboundQuotaRequest request) {
        return client.put("/outbound-settings/quota", MonthlyLimitBody.from(request), OutboundQuota.class);
    }

    /** Resumes sending after a pause. */
    public OutboundQuota resumeQuota() {
        return client.post("/outbound-settings/quota/resume", OutboundQuota.class);
    }

    /** Resets the usage counted against the custom limit. */
    public OutboundQuota resetLimit() {
        return client.post("/outbound-settings/quota/reset-limit", OutboundQuota.class);
    }

    /** Pauses transactional sending. */
    public OutboundQuota pauseQuota() {
        return client.post("/outbound-settings/quota/pause", OutboundQuota.class);
    }
}
