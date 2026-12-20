package io.sevk.resources;

import io.sevk.types.AudienceScopedListParams;
import java.util.HashMap;
import java.util.Map;

final class AudienceScopedListQuery {
    private AudienceScopedListQuery() {
    }

    static Map<String, String> from(AudienceScopedListParams params) {
        Map<String, String> query = new HashMap<>();

        if (params == null) {
            return query;
        }
        if (params.getAudienceId() != null) {
            query.put("audienceId", params.getAudienceId());
        }
        PaginationQuery.addTo(query, params);

        return query;
    }
}
