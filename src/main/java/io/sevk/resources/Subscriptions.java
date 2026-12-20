package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.SubscribeRequest;
import io.sevk.types.SubscribeResponse;
import io.sevk.types.UnsubscribeRequest;
import io.sevk.types.UnsubscribeResponse;

public class Subscriptions {
    private final SevkClient client;

    public Subscriptions(SevkClient client) {
        this.client = client;
    }

    /** Subscribes a contact, creating it if it does not exist. */
    public SubscribeResponse subscribe(SubscribeRequest req) {
        return client.post("/subscriptions/subscribe", req, SubscribeResponse.class);
    }

    /** Unsubscribes a contact from marketing email. */
    public UnsubscribeResponse unsubscribe(UnsubscribeRequest req) {
        return client.post("/subscriptions/unsubscribe", req, UnsubscribeResponse.class);
    }
}
