package io.sevk.resources;

import io.sevk.types.PaginatedParams;
import io.sevk.types.SearchableParams;
import io.sevk.types.SubscriptionFilterParams;
import java.util.Map;

final class PaginationQuery {
    private PaginationQuery() {
    }

    static void addTo(Map<String, String> query, PaginatedParams<?> params) {
        addOffset(query, params.getPage(), params.getLimit());
        addCursor(query, params.getAfter(), params.getBefore());
    }

    static void addTo(Map<String, String> query, SearchableParams<?> params) {
        addTo(query, (PaginatedParams<?>) params);
        if (params.getSearch() != null) {
            query.put("search", params.getSearch());
        }
    }

    static void addTo(Map<String, String> query, SubscriptionFilterParams<?> params) {
        addTo(query, (SearchableParams<?>) params);
        if (params.getSubscribed() != null) {
            query.put("subscribed", params.getSubscribed().toString());
        }
    }

    private static void addOffset(Map<String, String> query, Integer page, Integer limit) {
        if (page != null) {
            query.put("page", page.toString());
        }
        if (limit != null) {
            query.put("limit", limit.toString());
        }
    }

    private static void addCursor(Map<String, String> query, String after, String before) {
        if (after != null) {
            query.put("after", after);
        }
        if (before != null) {
            query.put("before", before);
        }
    }
}
