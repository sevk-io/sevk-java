package io.sevk.types;

import java.util.List;

public class PreviewSegmentResponse {
    private int contactsCount;
    private List<PreviewSegmentResponseContact> contacts;

    public int getContactsCount() {
        return contactsCount;
    }

    public List<PreviewSegmentResponseContact> getContacts() {
        return contacts;
    }
}
