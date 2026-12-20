package io.sevk.types;

public final class ListBroadcastsParams extends SearchableParams<ListBroadcastsParams> {
    private BroadcastLifecycleStatus status;

    public ListBroadcastsParams status(BroadcastLifecycleStatus status) {
        this.status = status;
        return this;
    }

    public BroadcastLifecycleStatus getStatus() {
        return status;
    }

    @Override
    protected ListBroadcastsParams self() {
        return this;
    }
}
