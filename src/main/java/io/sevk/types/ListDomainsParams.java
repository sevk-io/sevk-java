package io.sevk.types;

public final class ListDomainsParams extends PaginatedParams<ListDomainsParams> {
    private Boolean verified;

    public ListDomainsParams verified(Boolean verified) {
        this.verified = verified;
        return this;
    }

    public Boolean getVerified() {
        return verified;
    }

    @Override
    protected ListDomainsParams self() {
        return this;
    }
}
