package io.sevk.resources;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.types.ActivityListResponse;
import io.sevk.types.Contact;
import io.sevk.types.ContactBatchResponse;
import io.sevk.types.ContactListResponse;
import io.sevk.types.ContactUpdateFields;
import io.sevk.types.CreateContactBatchRequest;
import io.sevk.types.CreateContactRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.EventListResponse;
import io.sevk.types.ListContactActivityParams;
import io.sevk.types.ListContactEventsParams;
import io.sevk.types.ListContactsParams;
import io.sevk.types.UpdateContactBatchEntry;
import io.sevk.types.UpdateContactBatchRequest;
import io.sevk.types.UpdateContactRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Contacts {
    private final SevkClient client;

    public Contacts(SevkClient client) {
        this.client = client;
    }

    /** Lists contacts. */
    public ContactListResponse list() {
        return list(null);
    }

    /** Lists contacts. */
    public ContactListResponse list(ListContactsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getExternalId() != null) {
                queryParams.put("externalId", params.getExternalId());
            }
            if (params.getExcludeAudienceId() != null) {
                queryParams.put("excludeAudienceId", params.getExcludeAudienceId());
            }
        }

        return client.get("/contacts", queryParams, ContactListResponse.class);
    }

    /** Gets a contact. */
    public Contact get(String id) {
        return client.get(SevkClient.path("contacts", id), Contact.class);
    }

    /** Creates a contact. */
    public Contact create(String email) {
        return create(new CreateContactRequest(email));
    }

    /** Creates a contact. */
    public Contact create(CreateContactRequest request) {
        return client.post("/contacts", request, Contact.class);
    }

    /** Updates a contact. */
    public Contact update(String id, UpdateContactRequest request) {
        if (request == null) {
            return client.put(SevkClient.path("contacts", id), null, Contact.class);
        }

        JsonObject body = client.serializeObject(request);
        restoreClearedFields(body, request);

        return client.put(SevkClient.path("contacts", id), body, Contact.class);
    }

    /** Deletes a contact. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("contacts", id), DeleteResponse.class);
    }

    /** Creates many contacts in one request. */
    public ContactBatchResponse createBatch(CreateContactBatchRequest request) {
        return client.post("/contacts/batch", request, ContactBatchResponse.class);
    }

    /** Updates many contacts in one request, matched by email. */
    public ContactBatchResponse updateBatch(List<UpdateContactBatchEntry> contacts) {
        return updateBatch(new UpdateContactBatchRequest(contacts));
    }

    /** Updates many contacts in one request, matched by email. */
    public ContactBatchResponse updateBatch(List<UpdateContactBatchEntry> contacts, boolean triggerWorkflows) {
        return updateBatch(new UpdateContactBatchRequest(contacts).triggerWorkflows(triggerWorkflows));
    }

    /** Updates many contacts in one request, matched by email. */
    public ContactBatchResponse updateBatch(UpdateContactBatchRequest request) {
        JsonObject body = client.serializeObject(request);
        List<UpdateContactBatchEntry> updates = request.getContacts();

        if (updates != null && body.has("contacts") && body.get("contacts").isJsonArray()) {
            JsonArray contacts = body.getAsJsonArray("contacts");

            for (int i = 0; i < updates.size() && i < contacts.size(); i++) {
                UpdateContactBatchEntry entry = updates.get(i);

                if (entry != null && contacts.get(i).isJsonObject()) {
                    restoreClearedFields(contacts.get(i).getAsJsonObject(), entry);
                }
            }
        }

        return client.put("/contacts/batch", body, ContactBatchResponse.class);
    }

    /** Lists the activity of a contact. */
    public ActivityListResponse activity(String id) {
        return activity(id, null);
    }

    /** Lists the activity of a contact. */
    public ActivityListResponse activity(String id, ListContactActivityParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getFrom() != null) {
                queryParams.put("from", params.getFrom());
            }
            if (params.getTo() != null) {
                queryParams.put("to", params.getTo());
            }
        }

        return client.get(SevkClient.path("contacts", id, "activity"), queryParams, ActivityListResponse.class);
    }

    /** Lists the events of a contact. */
    public EventListResponse events(String id) {
        return events(id, null);
    }

    /** Lists the events of a contact. */
    public EventListResponse events(String id, ListContactEventsParams params) {
        return client.get(SevkClient.path("contacts", id, "events"), EventFilterQuery.from(params), EventListResponse.class);
    }

    private static void restoreClearedFields(JsonObject body, ContactUpdateFields<?> fields) {
        if (fields.isExternalIdSet() && fields.getExternalId() == null) {
            body.add("externalId", JsonNull.INSTANCE);
        }
        if (fields.isDataSet() && fields.getData() == null) {
            body.add("data", JsonNull.INSTANCE);
        }
    }
}
