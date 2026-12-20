package io.sevk.types;

public class UnsubscribeResponse {
    private boolean changed;
    private ContactSummary contact;

    public boolean isChanged() {
        return changed;
    }

    public ContactSummary getContact() {
        return contact;
    }
}
