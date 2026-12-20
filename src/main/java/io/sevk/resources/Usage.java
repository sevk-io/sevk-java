package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.ProjectUsage;

public class Usage {
    private final SevkClient client;

    public Usage(SevkClient client) {
        this.client = client;
    }

    /** Gets the usage and limits of the project. */
    public ProjectUsage get() {
        return client.get("/usage", ProjectUsage.class);
    }
}
