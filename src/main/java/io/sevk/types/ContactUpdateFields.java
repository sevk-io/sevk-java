package io.sevk.types;

import java.util.Map;

public abstract class ContactUpdateFields<T extends ContactUpdateFields<T>> {
    private String externalId;
    private Boolean subscribed;
    private Map<String, Object> data;
    private transient boolean externalIdSet;
    private transient boolean dataSet;

    protected abstract T self();

    public T externalId(String externalId) {
        this.externalId = externalId;
        this.externalIdSet = true;
        return self();
    }

    public T subscribed(Boolean subscribed) {
        this.subscribed = subscribed;
        return self();
    }

    public T data(Map<String, Object> data) {
        this.data = data;
        this.dataSet = true;
        return self();
    }

    public boolean isExternalIdSet() {
        return externalIdSet;
    }

    public boolean isDataSet() {
        return dataSet;
    }

    public String getExternalId() {
        return externalId;
    }

    public Boolean getSubscribed() {
        return subscribed;
    }

    public Map<String, Object> getData() {
        return data;
    }
}
