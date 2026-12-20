package io.sevk.types;

public abstract class EventFilterParams<T extends EventFilterParams<T>> extends PaginatedParams<T> {
    private String name;
    private String from;
    private String to;

    public T name(String name) {
        this.name = name;
        return self();
    }

    public T from(String from) {
        this.from = from;
        return self();
    }

    public T to(String to) {
        this.to = to;
        return self();
    }

    public String getName() {
        return name;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }
}
