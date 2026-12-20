package io.sevk.types;

public class DnsRecord {
    private DnsRecordType type;
    private String name;
    private String fqdn;
    private String value;

    public DnsRecordType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getFqdn() {
        return fqdn;
    }

    public String getValue() {
        return value;
    }
}
