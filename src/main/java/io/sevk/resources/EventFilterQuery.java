package io.sevk.resources;

import io.sevk.types.EventFilterParams;
import java.util.HashMap;
import java.util.Map;

final class EventFilterQuery {
    private EventFilterQuery() {
    }

    static Map<String, String> from(EventFilterParams<?> params) {
        Map<String, String> query = new HashMap<>();

        if (params == null) {
            return query;
        }
        PaginationQuery.addTo(query, params);
        if (params.getName() != null) {
            query.put("name", params.getName());
        }
        if (params.getFrom() != null) {
            query.put("from", params.getFrom());
        }
        if (params.getTo() != null) {
            query.put("to", params.getTo());
        }

        return query;
    }
}
