package io.sevk.types;

public final class ListEventsParams extends EventFilterParams<ListEventsParams> {
    private String contactId;

    public ListEventsParams contactId(String contactId) {
        this.contactId = contactId;
        return this;
    }

    public String getContactId() {
        return contactId;
    }

    @Override
    protected ListEventsParams self() {
        return this;
    }
}
