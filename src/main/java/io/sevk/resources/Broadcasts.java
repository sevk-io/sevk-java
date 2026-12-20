package io.sevk.resources;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.types.ActiveBroadcastListResponse;
import io.sevk.types.Broadcast;
import io.sevk.types.BroadcastAnalytics;
import io.sevk.types.BroadcastCostEstimate;
import io.sevk.types.BroadcastEmailListResponse;
import io.sevk.types.BroadcastListResponse;
import io.sevk.types.BroadcastRecipientEstimate;
import io.sevk.types.BroadcastRecipientEstimateRequest;
import io.sevk.types.BroadcastStatus;
import io.sevk.types.BroadcastSummary;
import io.sevk.types.BroadcastWithVariants;
import io.sevk.types.CreateBroadcastRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.ListBroadcastsParams;
import io.sevk.types.PaginationParams;
import io.sevk.types.SendTestRequest;
import io.sevk.types.SendTestResponse;
import io.sevk.types.UpdateBroadcastRequest;
import java.util.HashMap;
import java.util.Map;

public class Broadcasts {
    private final SevkClient client;

    public Broadcasts(SevkClient client) {
        this.client = client;
    }

    /** Lists broadcasts. */
    public BroadcastListResponse list() {
        return list(null);
    }

    /** Lists broadcasts. */
    public BroadcastListResponse list(ListBroadcastsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getStatus() != null) {
                queryParams.put("status", params.getStatus().name());
            }
        }

        return client.get("/broadcasts", queryParams, BroadcastListResponse.class);
    }

    /** Gets a broadcast. */
    public Broadcast get(String id) {
        return client.get(SevkClient.path("broadcasts", id), Broadcast.class);
    }

    /** Creates a draft broadcast. */
    public BroadcastWithVariants create(CreateBroadcastRequest request) {
        return client.post("/broadcasts", request, BroadcastWithVariants.class);
    }

    /** Updates a draft broadcast. */
    public BroadcastWithVariants update(String id, UpdateBroadcastRequest request) {
        if (request == null) {
            return client.put(SevkClient.path("broadcasts", id), null, BroadcastWithVariants.class);
        }

        JsonObject body = client.serializeObject(request);

        if (request.isReplyToSet() && request.getReplyTo() == null) {
            body.add("replyTo", JsonNull.INSTANCE);
        }
        if (request.isScheduledAtSet() && request.getScheduledAt() == null) {
            body.add("scheduledAt", JsonNull.INSTANCE);
        }
        if (request.isOpenTrackingSet() && request.getOpenTracking() == null) {
            body.add("openTracking", JsonNull.INSTANCE);
        }
        if (request.isClickTrackingSet() && request.getClickTracking() == null) {
            body.add("clickTracking", JsonNull.INSTANCE);
        }
        if (request.isVariantsSet() && request.getVariants() == null) {
            body.add("variants", JsonNull.INSTANCE);
        }
        if (request.isAbTestSet() && request.getAbTest() == null) {
            body.add("abTest", JsonNull.INSTANCE);
        }
        if (request.isAudienceIdSet() && request.getAudienceId() == null) {
            body.add("audienceId", JsonNull.INSTANCE);
        }
        if (request.isTopicIdSet() && request.getTopicId() == null) {
            body.add("topicId", JsonNull.INSTANCE);
        }
        if (request.isSegmentIdSet() && request.getSegmentId() == null) {
            body.add("segmentId", JsonNull.INSTANCE);
        }

        return client.put(SevkClient.path("broadcasts", id), body, BroadcastWithVariants.class);
    }

    /** Deletes a broadcast. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("broadcasts", id), DeleteResponse.class);
    }

    /** Sends a broadcast now or at its scheduled time. */
    public BroadcastSummary send(String id) {
        return client.post(SevkClient.path("broadcasts", id, "send"), BroadcastSummary.class);
    }

    /** Cancels a scheduled, starting or sending broadcast. */
    public BroadcastSummary cancel(String id) {
        return client.post(SevkClient.path("broadcasts", id, "cancel"), BroadcastSummary.class);
    }

    /** Sends a test copy of a broadcast. */
    public SendTestResponse test(String id, SendTestRequest request) {
        return test(id, request, null);
    }

    /** Sends a test copy of a broadcast. */
    public SendTestResponse test(String id, SendTestRequest request, SendOptions options) {
        return client.post(
            SevkClient.path("broadcasts", id, "test"),
            request,
            SendTestResponse.class,
            SendOptions.headers(options)
        );
    }

    /** Gets the analytics of a broadcast. */
    public BroadcastAnalytics analytics(String id) {
        return client.get(SevkClient.path("broadcasts", id, "analytics"), BroadcastAnalytics.class);
    }

    /** Gets the sending progress of a broadcast. */
    public BroadcastStatus status(String id) {
        return client.get(SevkClient.path("broadcasts", id, "status"), BroadcastStatus.class);
    }

    /** Lists the emails a broadcast produced. */
    public BroadcastEmailListResponse emails(String id) {
        return emails(id, null);
    }

    /** Lists the emails a broadcast produced. */
    public BroadcastEmailListResponse emails(String id, PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get(SevkClient.path("broadcasts", id, "emails"), queryParams, BroadcastEmailListResponse.class);
    }

    /** Estimates the cost of sending a broadcast. */
    public BroadcastCostEstimate estimateCost(String id) {
        return client.get(SevkClient.path("broadcasts", id, "estimate-cost"), BroadcastCostEstimate.class);
    }

    /** Counts the recipients a broadcast target resolves to. */
    public BroadcastRecipientEstimate estimateRecipients(BroadcastRecipientEstimateRequest request) {
        return client.post("/broadcasts/estimate-recipients", request, BroadcastRecipientEstimate.class);
    }

    /** Lists the broadcasts that are starting, sending or cancelling. */
    public ActiveBroadcastListResponse active() {
        return active(null);
    }

    /** Lists the broadcasts that are starting, sending or cancelling. */
    public ActiveBroadcastListResponse active(PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get("/broadcasts/active", queryParams, ActiveBroadcastListResponse.class);
    }
}
