package io.sevk.types;

import java.util.List;
import java.util.Map;

public abstract class WorkflowFields<T extends WorkflowFields<T>> {
    private String name;
    private WorkflowEmailType emailType;
    private Boolean ignoreFrequencyLimit;
    private WorkflowTrigger trigger;
    private WorkflowEntry entry;
    private List<WorkflowExitRule> exitRules;
    private WorkflowTimezone timezone;
    private WorkflowSendWindow sendWindow;
    private List<WorkflowStep> steps;
    private List<WorkflowEdge> edges;
    private Map<String, WorkflowLayoutPosition> layout;
    private String audienceId;
    private String topicId;
    private transient boolean entrySet;
    private transient boolean timezoneSet;
    private transient boolean sendWindowSet;
    private transient boolean layoutSet;
    private transient boolean audienceIdSet;
    private transient boolean topicIdSet;

    protected WorkflowFields() {
    }

    protected WorkflowFields(String name, WorkflowTrigger trigger) {
        this.name = name;
        this.trigger = trigger;
    }

    protected abstract T self();

    protected T name(String name) {
        this.name = name;
        return self();
    }

    public T emailType(WorkflowEmailType emailType) {
        this.emailType = emailType;
        return self();
    }

    public T ignoreFrequencyLimit(Boolean ignoreFrequencyLimit) {
        this.ignoreFrequencyLimit = ignoreFrequencyLimit;
        return self();
    }

    protected T trigger(WorkflowTrigger trigger) {
        this.trigger = trigger;
        return self();
    }

    public T entry(WorkflowEntry entry) {
        this.entry = entry;
        this.entrySet = true;
        return self();
    }

    public T exitRules(List<WorkflowExitRule> exitRules) {
        this.exitRules = exitRules;
        return self();
    }

    public T timezone(WorkflowTimezone timezone) {
        this.timezone = timezone;
        this.timezoneSet = true;
        return self();
    }

    public T sendWindow(WorkflowSendWindow sendWindow) {
        this.sendWindow = sendWindow;
        this.sendWindowSet = true;
        return self();
    }

    public T steps(List<WorkflowStep> steps) {
        this.steps = steps;
        return self();
    }

    public T edges(List<WorkflowEdge> edges) {
        this.edges = edges;
        return self();
    }

    public T layout(Map<String, WorkflowLayoutPosition> layout) {
        this.layout = layout;
        this.layoutSet = true;
        return self();
    }

    public T audienceId(String audienceId) {
        this.audienceId = audienceId;
        this.audienceIdSet = true;
        return self();
    }

    public T topicId(String topicId) {
        this.topicId = topicId;
        this.topicIdSet = true;
        return self();
    }

    public boolean isEntrySet() {
        return entrySet;
    }

    public boolean isTimezoneSet() {
        return timezoneSet;
    }

    public boolean isSendWindowSet() {
        return sendWindowSet;
    }

    public boolean isLayoutSet() {
        return layoutSet;
    }

    public boolean isAudienceIdSet() {
        return audienceIdSet;
    }

    public boolean isTopicIdSet() {
        return topicIdSet;
    }

    public String getName() {
        return name;
    }

    public WorkflowEmailType getEmailType() {
        return emailType;
    }

    public Boolean getIgnoreFrequencyLimit() {
        return ignoreFrequencyLimit;
    }

    public WorkflowTrigger getTrigger() {
        return trigger;
    }

    public WorkflowEntry getEntry() {
        return entry;
    }

    public List<WorkflowExitRule> getExitRules() {
        return exitRules;
    }

    public WorkflowTimezone getTimezone() {
        return timezone;
    }

    public WorkflowSendWindow getSendWindow() {
        return sendWindow;
    }

    public List<WorkflowStep> getSteps() {
        return steps;
    }

    public List<WorkflowEdge> getEdges() {
        return edges;
    }

    public Map<String, WorkflowLayoutPosition> getLayout() {
        return layout;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getTopicId() {
        return topicId;
    }
}
