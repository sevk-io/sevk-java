package io.sevk.types;

public class ProjectUsage {
    private String projectId;
    private String projectName;
    private Integer audienceLimit;
    private Integer contactLimit;
    private Integer broadcastLimit;
    private Integer domainLimit;
    private Integer webhookLimit;
    private String storageLimit;
    private String storageUsed;
    private int audiencesCount;
    private int contactsCount;
    private int broadcastsCount;
    private int monthlyBroadcastsUsed;
    private int domainsCount;
    private int webhooksCount;
    private int inboundEmailsCount;
    private InboundUsage inbound;
    private OutboundUsage outbound;
    private AutomationUsage automation;

    public String getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public Integer getAudienceLimit() {
        return audienceLimit;
    }

    public Integer getContactLimit() {
        return contactLimit;
    }

    public Integer getBroadcastLimit() {
        return broadcastLimit;
    }

    public Integer getDomainLimit() {
        return domainLimit;
    }

    public Integer getWebhookLimit() {
        return webhookLimit;
    }

    public String getStorageLimit() {
        return storageLimit;
    }

    public String getStorageUsed() {
        return storageUsed;
    }

    public int getAudiencesCount() {
        return audiencesCount;
    }

    public int getContactsCount() {
        return contactsCount;
    }

    public int getBroadcastsCount() {
        return broadcastsCount;
    }

    public int getMonthlyBroadcastsUsed() {
        return monthlyBroadcastsUsed;
    }

    public int getDomainsCount() {
        return domainsCount;
    }

    public int getWebhooksCount() {
        return webhooksCount;
    }

    public int getInboundEmailsCount() {
        return inboundEmailsCount;
    }

    public InboundUsage getInbound() {
        return inbound;
    }

    public OutboundUsage getOutbound() {
        return outbound;
    }

    public AutomationUsage getAutomation() {
        return automation;
    }
}
