package io.sevk.resources;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.types.AddInboundBlocklistRequest;
import io.sevk.types.CreateInboundRouteRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.InboundAttachmentDownload;
import io.sevk.types.InboundBlocklistEntry;
import io.sevk.types.InboundBlocklistListResponse;
import io.sevk.types.InboundEmail;
import io.sevk.types.InboundListResponse;
import io.sevk.types.InboundQuota;
import io.sevk.types.InboundRoute;
import io.sevk.types.InboundRouteListResponse;
import io.sevk.types.InboundSecurityConfig;
import io.sevk.types.InboundStats;
import io.sevk.types.InboundStatsParams;
import io.sevk.types.ListInboundParams;
import io.sevk.types.PaginationParams;
import io.sevk.types.UpdateInboundQuotaRequest;
import io.sevk.types.UpdateInboundRouteRequest;
import io.sevk.types.UpdateInboundSecurityRequest;
import java.util.HashMap;
import java.util.Map;

public class Inbound {
    private final SevkClient client;

    public Inbound(SevkClient client) {
        this.client = client;
    }

    /** Lists received emails. */
    public InboundListResponse list() {
        return list(null);
    }

    /** Lists received emails. */
    public InboundListResponse list(ListInboundParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getStatus() != null) {
                queryParams.put("status", params.getStatus().name());
            }
            if (params.getDomainId() != null) {
                queryParams.put("domainId", params.getDomainId());
            }
            if (params.getBroadcastId() != null) {
                queryParams.put("broadcastId", params.getBroadcastId());
            }
            if (params.getIsSpam() != null) {
                queryParams.put("isSpam", params.getIsSpam().toString());
            }
            if (params.getIsVirus() != null) {
                queryParams.put("isVirus", params.getIsVirus().toString());
            }
        }

        return client.get("/inbound", queryParams, InboundListResponse.class);
    }

    /** Gets a received email. */
    public InboundEmail get(String id) {
        return client.get(SevkClient.path("inbound", id), InboundEmail.class);
    }

    /** Deletes a received email. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("inbound", id), DeleteResponse.class);
    }

    /** Gets inbound totals. */
    public InboundStats stats() {
        return stats(null);
    }

    /** Gets inbound totals. */
    public InboundStats stats(InboundStatsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null && params.getDomainId() != null) {
            queryParams.put("domainId", params.getDomainId());
        }

        return client.get("/inbound/stats", queryParams, InboundStats.class);
    }

    /** Gets a download URL for an attachment. */
    public InboundAttachmentDownload downloadAttachment(String inboundEmailId, String attachmentId) {
        return client.get(
                SevkClient.path("inbound", inboundEmailId, "attachments", attachmentId, "download"),
                InboundAttachmentDownload.class
        );
    }

    /** Lists inbound routes. */
    public InboundRouteListResponse listRoutes() {
        return listRoutes(null);
    }

    /** Lists inbound routes. */
    public InboundRouteListResponse listRoutes(PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get(
                "/inbound-settings/routes",
                queryParams,
                InboundRouteListResponse.class
        );
    }

    /** Gets an inbound route. */
    public InboundRoute getRoute(String id) {
        return client.get(SevkClient.path("inbound-settings", "routes", id), InboundRoute.class);
    }

    /** Creates an inbound route. */
    public InboundRoute createRoute(CreateInboundRouteRequest request) {
        return client.post("/inbound-settings/routes", request, InboundRoute.class);
    }

    /** Updates an inbound route. */
    public InboundRoute updateRoute(String id, UpdateInboundRouteRequest request) {
        return client.put(SevkClient.path("inbound-settings", "routes", id), request, InboundRoute.class);
    }

    /** Deletes an inbound route. */
    public DeleteResponse deleteRoute(String id) {
        return client.delete(SevkClient.path("inbound-settings", "routes", id), DeleteResponse.class);
    }

    /** Lists blocked senders. */
    public InboundBlocklistListResponse listBlocklist() {
        return listBlocklist(null);
    }

    /** Lists blocked senders. */
    public InboundBlocklistListResponse listBlocklist(PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get(
                "/inbound-settings/blocklist",
                queryParams,
                InboundBlocklistListResponse.class
        );
    }

    /** Blocks a sender. */
    public InboundBlocklistEntry addBlocklistEntry(AddInboundBlocklistRequest request) {
        return client.post("/inbound-settings/blocklist", request, InboundBlocklistEntry.class);
    }

    /** Unblocks a sender. */
    public DeleteResponse removeBlocklistEntry(String id) {
        return client.delete(SevkClient.path("inbound-settings", "blocklist", id), DeleteResponse.class);
    }

    /** Gets the inbound quota. */
    public InboundQuota getQuota() {
        return client.get("/inbound-settings/quota", InboundQuota.class);
    }

    /** Sets the inbound monthly limit. */
    public InboundQuota updateQuota(UpdateInboundQuotaRequest request) {
        return client.put("/inbound-settings/quota", MonthlyLimitBody.from(request), InboundQuota.class);
    }

    /** Resumes inbound after a quota pause. */
    public InboundQuota resumeQuota() {
        return client.post("/inbound-settings/quota/resume", InboundQuota.class);
    }

    /** Gets the inbound security settings of a domain. */
    public InboundSecurityConfig getSecurityConfig(String domainId) {
        return client.get(SevkClient.path("inbound-settings", "security", domainId), InboundSecurityConfig.class);
    }

    /** Updates the inbound security settings of a domain. */
    public InboundSecurityConfig updateSecurityConfig(String domainId, UpdateInboundSecurityRequest request) {
        JsonObject body = request == null ? new JsonObject() : client.serializeObject(request);

        if (request != null && request.hasSpamThreshold() && request.getSpamThreshold() == null) {
            body.add("spamThreshold", JsonNull.INSTANCE);
        }

        return client.put(SevkClient.path("inbound-settings", "security", domainId), body, InboundSecurityConfig.class);
    }
}
