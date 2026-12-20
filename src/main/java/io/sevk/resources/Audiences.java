package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.AddContactsRequest;
import io.sevk.types.AddContactsResponse;
import io.sevk.types.Audience;
import io.sevk.types.AudienceListResponse;
import io.sevk.types.AudienceMutationResponse;
import io.sevk.types.ContactListResponse;
import io.sevk.types.CreateAudienceRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.ListAudienceContactsParams;
import io.sevk.types.ListParams;
import io.sevk.types.RemoveContactResponse;
import io.sevk.types.UpdateAudienceRequest;
import java.util.HashMap;
import java.util.Map;

public class Audiences {
    private final SevkClient client;

    public Audiences(SevkClient client) {
        this.client = client;
    }

    /** Lists audiences. */
    public AudienceListResponse list() {
        return list(null);
    }

    /** Lists audiences. */
    public AudienceListResponse list(ListParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get("/audiences", queryParams, AudienceListResponse.class);
    }

    /** Gets an audience. */
    public Audience get(String id) {
        return client.get(SevkClient.path("audiences", id), Audience.class);
    }

    /** Creates an audience. */
    public AudienceMutationResponse create(CreateAudienceRequest request) {
        return client.post("/audiences", request, AudienceMutationResponse.class);
    }

    /** Updates an audience. */
    public AudienceMutationResponse update(String id, UpdateAudienceRequest request) {
        return client.put(SevkClient.path("audiences", id), request, AudienceMutationResponse.class);
    }

    /** Deletes an audience and keeps its contacts. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("audiences", id), DeleteResponse.class);
    }

    /** Adds contacts to an audience. */
    public AddContactsResponse addContacts(String audienceId, AddContactsRequest request) {
        return client.post(SevkClient.path("audiences", audienceId, "contacts"), request, AddContactsResponse.class);
    }

    /** Lists the contacts in an audience. */
    public ContactListResponse listContacts(String audienceId) {
        return listContacts(audienceId, null);
    }

    /** Lists the contacts in an audience. */
    public ContactListResponse listContacts(String audienceId, ListAudienceContactsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getExcludeTopicId() != null) {
                queryParams.put("excludeTopicId", params.getExcludeTopicId());
            }
        }

        return client.get(SevkClient.path("audiences", audienceId, "contacts"), queryParams, ContactListResponse.class);
    }

    /** Removes a contact from an audience. */
    public RemoveContactResponse removeContact(String audienceId, String contactId) {
        return client.delete(SevkClient.path("audiences", audienceId, "contacts", contactId), RemoveContactResponse.class);
    }
}
