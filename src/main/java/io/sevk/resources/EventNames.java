package io.sevk.resources;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.types.CreateEventDefinitionRequest;
import io.sevk.types.DeleteEventDefinitionResponse;
import io.sevk.types.EventDefinition;
import io.sevk.types.EventDefinitionListResponse;
import io.sevk.types.PaginationParams;
import io.sevk.types.UpdateEventDefinitionRequest;
import java.util.HashMap;
import java.util.Map;

public class EventNames {
    private final SevkClient client;

    public EventNames(SevkClient client) {
        this.client = client;
    }

    /** Lists event definitions. */
    public EventDefinitionListResponse list() {
        return list(null);
    }

    /** Lists event definitions. */
    public EventDefinitionListResponse list(PaginationParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get("/events/names", queryParams, EventDefinitionListResponse.class);
    }

    /** Gets an event definition. */
    public EventDefinition get(String name) {
        return client.get(SevkClient.path("events", "names", name), EventDefinition.class);
    }

    /** Creates an event definition. */
    public EventDefinition create(CreateEventDefinitionRequest request) {
        return client.post("/events/names", request, EventDefinition.class);
    }

    /** Replaces the schema of an event definition. */
    public EventDefinition update(String name, UpdateEventDefinitionRequest request) {
        JsonObject body = client.serializeObject(request);

        if (request.getSchema() == null) {
            body.add("schema", JsonNull.INSTANCE);
        }

        return client.put(SevkClient.path("events", "names", name), body, EventDefinition.class);
    }

    /** Deletes an event definition. */
    public DeleteEventDefinitionResponse delete(String name) {
        return client.delete(SevkClient.path("events", "names", name), DeleteEventDefinitionResponse.class);
    }
}
