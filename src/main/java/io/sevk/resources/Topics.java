package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.AddContactsRequest;
import io.sevk.types.AddContactsResponse;
import io.sevk.types.AudienceScopedListParams;
import io.sevk.types.ContactListResponse;
import io.sevk.types.CreateTopicRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.ListTopicContactsParams;
import io.sevk.types.RemoveTopicContactResponse;
import io.sevk.types.Topic;
import io.sevk.types.TopicListResponse;
import io.sevk.types.TopicMutationResponse;
import io.sevk.types.UpdateTopicRequest;
import java.util.HashMap;
import java.util.Map;

public class Topics {
    private final SevkClient client;

    public Topics(SevkClient client) {
        this.client = client;
    }

    /** Lists topics. */
    public TopicListResponse list() {
        return list(null);
    }

    /** Lists topics. */
    public TopicListResponse list(AudienceScopedListParams params) {
        return client.get("/topics", AudienceScopedListQuery.from(params), TopicListResponse.class);
    }

    /** Creates a topic. */
    public TopicMutationResponse create(CreateTopicRequest request) {
        return client.post("/topics", request, TopicMutationResponse.class);
    }

    /** Gets a topic. */
    public Topic get(String id) {
        return client.get(SevkClient.path("topics", id), Topic.class);
    }

    /** Updates a topic. */
    public TopicMutationResponse update(String id, UpdateTopicRequest request) {
        return client.put(SevkClient.path("topics", id), request, TopicMutationResponse.class);
    }

    /** Deletes a topic. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("topics", id), DeleteResponse.class);
    }

    /** Adds contacts to a topic. */
    public AddContactsResponse addContacts(String id, AddContactsRequest request) {
        return client.post(SevkClient.path("topics", id, "contacts"), request, AddContactsResponse.class);
    }

    /** Removes a contact from a topic. */
    public RemoveTopicContactResponse removeContact(String id, String contactId) {
        return client.delete(SevkClient.path("topics", id, "contacts", contactId), RemoveTopicContactResponse.class);
    }

    /** Lists the contacts in a topic. */
    public ContactListResponse listContacts(String id) {
        return listContacts(id, null);
    }

    /** Lists the contacts in a topic. */
    public ContactListResponse listContacts(String id, ListTopicContactsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
        }

        return client.get(SevkClient.path("topics", id, "contacts"), queryParams, ContactListResponse.class);
    }
}
