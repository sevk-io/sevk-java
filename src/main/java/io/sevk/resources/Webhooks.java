package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.CreateWebhookRequest;
import io.sevk.types.CreatedWebhook;
import io.sevk.types.DeleteResponse;
import io.sevk.types.PaginationParams;
import io.sevk.types.RotateWebhookResponse;
import io.sevk.types.UpdateWebhookRequest;
import io.sevk.types.Webhook;
import io.sevk.types.WebhookEventsResponse;
import io.sevk.types.WebhookListResponse;
import io.sevk.types.WebhookTestResponse;
import java.util.HashMap;
import java.util.Map;

public class Webhooks {
    private final SevkClient client;

    public Webhooks(SevkClient client) {
        this.client = client;
    }

    /** Rotates the signing secret of a webhook. */
    public RotateWebhookResponse rotate(String id) {
        return client.post(SevkClient.path("webhooks", id, "rotate"), RotateWebhookResponse.class);
    }

    /** Lists webhooks. */
    public WebhookListResponse list() {
        return list(null);
    }

    /** Lists webhooks. */
    public WebhookListResponse list(PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get("/webhooks", queryParams, WebhookListResponse.class);
    }

    /** Gets a webhook. */
    public Webhook get(String id) {
        return client.get(SevkClient.path("webhooks", id), Webhook.class);
    }

    /** Creates a webhook. */
    public CreatedWebhook create(CreateWebhookRequest request) {
        return client.post("/webhooks", request, CreatedWebhook.class);
    }

    /** Updates a webhook. */
    public Webhook update(String id, UpdateWebhookRequest request) {
        return client.put(SevkClient.path("webhooks", id), request, Webhook.class);
    }

    /** Deletes a webhook. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("webhooks", id), DeleteResponse.class);
    }

    /** Sends a test delivery to a webhook. */
    public WebhookTestResponse test(String id) {
        return client.post(SevkClient.path("webhooks", id, "test"), WebhookTestResponse.class);
    }

    /** Lists the event types a webhook can subscribe to. */
    public WebhookEventsResponse events() {
        return client.get("/webhooks/events", WebhookEventsResponse.class);
    }
}
