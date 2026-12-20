package io.sevk.resources;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.markup.Renderer;
import io.sevk.types.Email;
import io.sevk.types.SendBatchResponse;
import io.sevk.types.SendEmailBatchItem;
import io.sevk.types.SendEmailBatchRequest;
import io.sevk.types.SendEmailRequest;
import io.sevk.types.SendEmailResponse;
import io.sevk.types.UpdateScheduledEmailRequest;

public class Emails {
    private final SevkClient client;

    public Emails(SevkClient client) {
        this.client = client;
    }

    private JsonObject wireEmail(Object request, String markup) {
        JsonObject wire = client.serializeObject(request);

        if (markup != null && !markup.isEmpty()) {
            wire.addProperty("html", Renderer.render(markup));
        }

        return wire;
    }

    /** Gets an email. */
    public Email get(String id) {
        return client.get(SevkClient.path("emails", id), Email.class);
    }

    /** Reschedules a scheduled email. */
    public Email update(String id, UpdateScheduledEmailRequest request) {
        return client.put(SevkClient.path("emails", id), request, Email.class);
    }

    /** Cancels a scheduled email. */
    public Email cancel(String id) {
        return client.post(SevkClient.path("emails", id, "cancel"), Email.class);
    }

    /** Sends an email. */
    public SendEmailResponse send(SendEmailRequest request) {
        return send(request, null);
    }

    /** Sends an email. */
    public SendEmailResponse send(SendEmailRequest request, SendOptions options) {
        return client.post("/emails", wireEmail(request, request.getMarkup()), SendEmailResponse.class, SendOptions.headers(options));
    }

    /** Sends up to 100 emails in one request. */
    public SendBatchResponse sendBatch(SendEmailBatchRequest request) {
        return sendBatch(request, null);
    }

    /** Sends up to 100 emails in one request. */
    public SendBatchResponse sendBatch(SendEmailBatchRequest request, SendOptions options) {
        JsonObject body = new JsonObject();

        if (request.getEmails() != null) {
            JsonArray emails = new JsonArray();

            for (SendEmailBatchItem email : request.getEmails()) {
                emails.add(email == null ? JsonNull.INSTANCE : wireEmail(email, email.getMarkup()));
            }

            body.add("emails", emails);
        }

        return client.post("/emails/batch", body, SendBatchResponse.class, SendOptions.headers(options));
    }
}
