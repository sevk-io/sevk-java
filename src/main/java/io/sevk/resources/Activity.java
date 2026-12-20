package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.ActivityListResponse;
import io.sevk.types.ActivityStats;
import io.sevk.types.ListActivityParams;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Activity {
    private final SevkClient client;

    public Activity(SevkClient client) {
        this.client = client;
    }

    /** Lists activity. */
    public ActivityListResponse list() {
        return list((ListActivityParams) null);
    }

    /** Lists activity. */
    public ActivityListResponse list(ListActivityParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getEventType() != null) {
                queryParams.put("eventType", params.getEventType().name());
            }
            if (params.getAction() != null) {

                queryParams.put("action", params.getAction().stream()
                        .map(Enum::name)
                        .collect(Collectors.joining(",")));
            }
            if (params.getFrom() != null) {
                queryParams.put("from", params.getFrom());
            }
            if (params.getTo() != null) {
                queryParams.put("to", params.getTo());
            }
        }

        return client.get("/activity", queryParams, ActivityListResponse.class);
    }

    /** Gets email totals and rates for the project. */
    public ActivityStats stats() {
        return client.get("/activity/stats", ActivityStats.class);
    }
}
