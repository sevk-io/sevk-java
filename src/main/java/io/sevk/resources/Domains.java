package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.CreateDomainRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.DnsRecordsResponse;
import io.sevk.types.DomainListResponse;
import io.sevk.types.DomainRead;
import io.sevk.types.InboundVerifyResult;
import io.sevk.types.ListDomainsParams;
import io.sevk.types.RegionListResponse;
import io.sevk.types.UpdateDomainRequest;
import java.util.HashMap;
import java.util.Map;

public class Domains {
    private final SevkClient client;

    public Domains(SevkClient client) {
        this.client = client;
    }

    /** Lists domains. */
    public DomainListResponse list() {
        return list((ListDomainsParams) null);
    }

    /** Lists domains. */
    public DomainListResponse list(Boolean verified) {
        return list(new ListDomainsParams().verified(verified));
    }

    /** Lists domains. */
    public DomainListResponse list(ListDomainsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getVerified() != null) {
                queryParams.put("verified", params.getVerified().toString());
            }
        }

        return client.get("/domains", queryParams, DomainListResponse.class);
    }

    /** Gets a domain. */
    public DomainRead get(String id) {
        return client.get(SevkClient.path("domains", id), DomainRead.class);
    }

    /** Adds a sending or receiving domain. */
    public DomainRead create(CreateDomainRequest request) {
        return client.post("/domains", request, DomainRead.class);
    }

    /** Updates a domain. */
    public DomainRead update(String id, UpdateDomainRequest request) {
        return client.put(SevkClient.path("domains", id), request, DomainRead.class);
    }

    /** Deletes a domain. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("domains", id), DeleteResponse.class);
    }

    /** Verifies the sending DNS records of a domain. */
    public DomainRead verify(String id) {
        return client.post(SevkClient.path("domains", id, "verify"), DomainRead.class);
    }

    /** Verifies the inbound MX record and the ownership TXT record of a domain. */
    public InboundVerifyResult verifyInbound(String id) {
        return client.post(SevkClient.path("domains", id, "inbound", "verify"), InboundVerifyResult.class);
    }

    /** Gets the DNS records a domain needs. */
    public DnsRecordsResponse dnsRecords(String id) {
        return client.get(SevkClient.path("domains", id, "dns-records"), DnsRecordsResponse.class);
    }

    /** Lists the regions available for sending. */
    public RegionListResponse regions() {
        return client.get("/domains/regions", RegionListResponse.class);
    }
}
