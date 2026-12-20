package io.sevk.types;

public class SubscribeResponse {
    private boolean changed;
    private ContactSummary contact;
    private SubscribeResponseAudience audience;

    public boolean isChanged() {
        return changed;
    }

    public ContactSummary getContact() {
        return contact;
    }

    public SubscribeResponseAudience getAudience() {
        return audience;
    }
}
