package io.sevk.types;

public abstract class SearchableParams<T extends SearchableParams<T>> extends PaginatedParams<T> {
    private String search;

    public T search(String search) {
        this.search = search;
        return self();
    }

    public String getSearch() {
        return search;
    }
}
