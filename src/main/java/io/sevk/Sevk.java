package io.sevk;

import io.sevk.resources.Activity;
import io.sevk.resources.Audiences;
import io.sevk.resources.Broadcasts;
import io.sevk.resources.Contacts;
import io.sevk.resources.Domains;
import io.sevk.resources.Emails;
import io.sevk.resources.Events;
import io.sevk.resources.Inbound;
import io.sevk.resources.Outbound;
import io.sevk.resources.Segments;
import io.sevk.resources.Subscriptions;
import io.sevk.resources.Templates;
import io.sevk.resources.Topics;
import io.sevk.resources.Usage;
import io.sevk.resources.Webhooks;
import io.sevk.resources.Workflows;

public class Sevk {
    private final Contacts contacts;
    private final Audiences audiences;
    private final Templates templates;
    private final Broadcasts broadcasts;
    private final Domains domains;
    private final Topics topics;
    private final Segments segments;
    private final Subscriptions subscriptions;
    private final Emails emails;
    private final Webhooks webhooks;
    private final Activity activity;
    private final Inbound inbound;
    private final Outbound outbound;
    private final Usage usage;
    private final Events events;
    private final Workflows workflows;

    /** Creates a client for the sevk API. */
    public Sevk(String apiKey) {
        this(apiKey, new SevkOptions());
    }

    /** Creates a client for the sevk API. */
    public Sevk(String apiKey, SevkOptions options) {
        SevkClient client = new SevkClient(apiKey, options);
        this.contacts = new Contacts(client);
        this.audiences = new Audiences(client);
        this.templates = new Templates(client);
        this.broadcasts = new Broadcasts(client);
        this.domains = new Domains(client);
        this.topics = new Topics(client);
        this.segments = new Segments(client);
        this.subscriptions = new Subscriptions(client);
        this.emails = new Emails(client);
        this.webhooks = new Webhooks(client);
        this.activity = new Activity(client);
        this.inbound = new Inbound(client);
        this.outbound = new Outbound(client);
        this.usage = new Usage(client);
        this.events = new Events(client);
        this.workflows = new Workflows(client);
    }

    public Contacts contacts() {
        return contacts;
    }

    public Audiences audiences() {
        return audiences;
    }

    public Templates templates() {
        return templates;
    }

    public Broadcasts broadcasts() {
        return broadcasts;
    }

    public Domains domains() {
        return domains;
    }

    public Topics topics() {
        return topics;
    }

    public Segments segments() {
        return segments;
    }

    public Subscriptions subscriptions() {
        return subscriptions;
    }

    public Emails emails() {
        return emails;
    }

    public Webhooks webhooks() {
        return webhooks;
    }

    public Activity activity() {
        return activity;
    }

    public Inbound inbound() {
        return inbound;
    }

    public Outbound outbound() {
        return outbound;
    }

    public Usage usage() {
        return usage;
    }

    public Events events() {
        return events;
    }

    public Workflows workflows() {
        return workflows;
    }

}
