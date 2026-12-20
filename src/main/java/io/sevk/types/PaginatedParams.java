package io.sevk.types;

public abstract class PaginatedParams<T extends PaginatedParams<T>> {
    private Integer page;
    private Integer limit;
    private String after;
    private String before;

    protected abstract T self();

    public T page(Integer page) {
        this.page = page;
        return self();
    }

    public T limit(Integer limit) {
        this.limit = limit;
        return self();
    }

    public T after(String after) {
        this.after = after;
        return self();
    }

    public T before(String before) {
        this.before = before;
        return self();
    }

    public Integer getPage() {
        return page;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getAfter() {
        return after;
    }

    public String getBefore() {
        return before;
    }
}
