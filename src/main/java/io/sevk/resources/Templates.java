package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.CreateTemplateRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.DuplicateTemplateRequest;
import io.sevk.types.ListParams;
import io.sevk.types.Template;
import io.sevk.types.TemplateListResponse;
import io.sevk.types.UpdateTemplateRequest;
import java.util.HashMap;
import java.util.Map;

public class Templates {
    private final SevkClient client;

    public Templates(SevkClient client) {
        this.client = client;
    }

    /** Lists templates. */
    public TemplateListResponse list() {
        return list(null);
    }

    /** Lists templates. */
    public TemplateListResponse list(ListParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get("/templates", queryParams, TemplateListResponse.class);
    }

    /** Gets a template. */
    public Template get(String id) {
        return client.get(SevkClient.path("templates", id), Template.class);
    }

    /** Creates a template. */
    public Template create(CreateTemplateRequest request) {
        return client.post("/templates", request, Template.class);
    }

    /** Updates a template. */
    public Template update(String id, UpdateTemplateRequest request) {
        return client.put(SevkClient.path("templates", id), request, Template.class);
    }

    /** Deletes a template. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("templates", id), DeleteResponse.class);
    }

    /** Duplicates a template. */
    public Template duplicate(String id) {
        return client.post(SevkClient.path("templates", id, "duplicate"), Template.class);
    }

    /** Duplicates a template. */
    public Template duplicate(String id, DuplicateTemplateRequest request) {
        if (request == null) {
            return duplicate(id);
        }

        return client.post(SevkClient.path("templates", id, "duplicate"), request, Template.class);
    }
}
