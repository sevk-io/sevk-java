package io.sevk.types;

import java.util.List;

public class AddContactsResponse {
    private int addedCount;
    private List<ContactSummary> contacts;

    public int getAddedCount() {
        return addedCount;
    }

    public List<ContactSummary> getContacts() {
        return contacts;
    }
}
