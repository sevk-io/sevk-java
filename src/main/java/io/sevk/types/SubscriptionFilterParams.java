package io.sevk.types;

public abstract class SubscriptionFilterParams<T extends SubscriptionFilterParams<T>> extends SearchableParams<T> {
    private Boolean subscribed;

    public T subscribed(Boolean subscribed) {
        this.subscribed = subscribed;
        return self();
    }

    public Boolean getSubscribed() {
        return subscribed;
    }
}
