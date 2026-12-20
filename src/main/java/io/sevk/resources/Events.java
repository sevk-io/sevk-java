package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.ContactEvent;
import io.sevk.types.EventListResponse;
import io.sevk.types.ListEventsParams;
import io.sevk.types.SendBatchResponse;
import io.sevk.types.SendEventBatchRequest;
import io.sevk.types.SendEventRequest;
import io.sevk.types.SendEventResponse;
import io.sevk.types.SimulateEventResponse;
import java.util.Map;

public class Events {
    private final SevkClient client;
    private final EventNames names;

    public Events(SevkClient client) {
        this.client = client;
        this.names = new EventNames(client);
    }

    public EventNames names() {
        return names;
    }

    /** Records an event. */
    public SendEventResponse send(SendEventRequest request) {
        return send(request, null);
    }

    /** Records an event. */
    public SendEventResponse send(SendEventRequest request, SendOptions options) {
        return client.post("/events", request, SendEventResponse.class, SendOptions.headers(options));
    }

    /** Records up to 500 events in one request. */
    public SendBatchResponse sendBatch(SendEventBatchRequest request) {
        return sendBatch(request, null);
    }

    /** Records up to 500 events in one request. */
    public SendBatchResponse sendBatch(SendEventBatchRequest request, SendOptions options) {
        return client.post("/events/batch", request, SendBatchResponse.class, SendOptions.headers(options));
    }

    /** Shows what workflows would do with an event without recording it. */
    public SimulateEventResponse simulate(SendEventRequest request) {
        return client.post("/events/simulate", request, SimulateEventResponse.class);
    }

    /** Lists events. */
    public EventListResponse list() {
        return list(null);
    }

    /** Lists events. */
    public EventListResponse list(ListEventsParams params) {
        Map<String, String> queryParams = EventFilterQuery.from(params);

        if (params != null && params.getContactId() != null) {
            queryParams.put("contactId", params.getContactId());
        }

        return client.get("/events", queryParams, EventListResponse.class);
    }

    /** Gets an event. */
    public ContactEvent get(String id) {
        return client.get(SevkClient.path("events", id), ContactEvent.class);
    }
}
