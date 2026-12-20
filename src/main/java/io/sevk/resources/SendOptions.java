package io.sevk.resources;

import java.util.Collections;
import java.util.Map;

public class SendOptions {
    public String idempotencyKey;

    public SendOptions idempotencyKey(String key) {
        this.idempotencyKey = key;

        return this;
    }

    static Map<String, String> headers(SendOptions options) {
        if (options == null || options.idempotencyKey == null) {
            return null;
        }

        return Collections.singletonMap("Idempotency-Key", options.idempotencyKey);
    }
}
