package io.sevk.types;

import java.util.List;

public class DomainRead extends DomainSummary {
    private String verificationToken;
    private List<String> dkimTokens;
    private List<DnsRecord> dnsRecords;

    public String getVerificationToken() {
        return verificationToken;
    }

    public List<String> getDkimTokens() {
        return dkimTokens;
    }

    public List<DnsRecord> getDnsRecords() {
        return dnsRecords;
    }
}
