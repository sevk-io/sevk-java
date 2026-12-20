package io.sevk.types;

public final class ListContactActivityParams extends PaginatedParams<ListContactActivityParams> {
    private String from;
    private String to;

    public ListContactActivityParams from(String from) {
        this.from = from;
        return this;
    }

    public ListContactActivityParams to(String to) {
        this.to = to;
        return this;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    @Override
    protected ListContactActivityParams self() {
        return this;
    }
}
