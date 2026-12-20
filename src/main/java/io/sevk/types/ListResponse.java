package io.sevk.types;

import java.util.List;

public class ListResponse<T> {
    private List<T> items;
    private Integer total;
    private Integer page;
    private Integer totalPages;
    private Boolean hasMore;
    private String nextCursor;
    private String prevCursor;

    public List<T> getItems() {
        return items;
    }

    public Integer getTotal() {
        return total;
    }

    public Integer getPage() {
        return page;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public Boolean getHasMore() {
        return hasMore;
    }

    public String getNextCursor() {
        return nextCursor;
    }

    public String getPrevCursor() {
        return prevCursor;
    }
}
