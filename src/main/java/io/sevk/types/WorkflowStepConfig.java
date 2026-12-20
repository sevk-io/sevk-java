package io.sevk.types;

import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

public class WorkflowStepConfig {
    private String templateId;
    private String from;
    private String subject;
    private String replyTo;
    private Boolean ignoreSendWindow;
    private String duration;
    private String until;
    private String offset;
    private String time;
    private String eventName;
    private String timeout;
    private WorkflowRuleSet filter;
    private String match;
    private String emailStep;
    private List<WorkflowRule> rules;
    private WorkflowLogicalOperator operator;
    private List<WorkflowRuleGroup> groups;
    private Map<String, Object> data;
    private Boolean subscribed;
    private String audienceId;
    private List<WorkflowSplitVariant> variants;
    private WorkflowSplitWinner winner;
    private String url;
    private WorkflowWebhookMethod method;
    private Map<String, String> headers;
    @JsonAdapter(value = JsonValueAdapter.class, nullSafe = false)
    private Object body;
    private WorkflowWebhookFailure onFailure;
    private String reason;

    public WorkflowStepConfig templateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

    public WorkflowStepConfig from(String from) {
        this.from = from;
        return this;
    }

    public WorkflowStepConfig subject(String subject) {
        this.subject = subject;
        return this;
    }

    public WorkflowStepConfig replyTo(String replyTo) {
        this.replyTo = replyTo;
        return this;
    }

    public WorkflowStepConfig ignoreSendWindow(Boolean ignoreSendWindow) {
        this.ignoreSendWindow = ignoreSendWindow;
        return this;
    }

    public WorkflowStepConfig duration(String duration) {
        this.duration = duration;
        return this;
    }

    public WorkflowStepConfig until(String until) {
        this.until = until;
        return this;
    }

    public WorkflowStepConfig offset(String offset) {
        this.offset = offset;
        return this;
    }

    public WorkflowStepConfig time(String time) {
        this.time = time;
        return this;
    }

    public WorkflowStepConfig eventName(String eventName) {
        this.eventName = eventName;
        return this;
    }

    public WorkflowStepConfig timeout(String timeout) {
        this.timeout = timeout;
        return this;
    }

    public WorkflowStepConfig filter(WorkflowRuleSet filter) {
        this.filter = filter;
        return this;
    }

    public WorkflowStepConfig match(String match) {
        this.match = match;
        return this;
    }

    public WorkflowStepConfig emailStep(String emailStep) {
        this.emailStep = emailStep;
        return this;
    }

    public WorkflowStepConfig rules(List<WorkflowRule> rules) {
        this.rules = rules;
        return this;
    }

    public WorkflowStepConfig operator(WorkflowLogicalOperator operator) {
        this.operator = operator;
        return this;
    }

    public WorkflowStepConfig groups(List<WorkflowRuleGroup> groups) {
        this.groups = groups;
        return this;
    }

    public WorkflowStepConfig data(Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public WorkflowStepConfig subscribed(Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public WorkflowStepConfig audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public WorkflowStepConfig variants(List<WorkflowSplitVariant> variants) {
        this.variants = variants;
        return this;
    }

    public WorkflowStepConfig winner(WorkflowSplitWinner winner) {
        this.winner = winner;
        return this;
    }

    public WorkflowStepConfig url(String url) {
        this.url = url;
        return this;
    }

    public WorkflowStepConfig method(WorkflowWebhookMethod method) {
        this.method = method;
        return this;
    }

    public WorkflowStepConfig headers(Map<String, String> headers) {
        this.headers = headers;
        return this;
    }

    public WorkflowStepConfig body(Object body) {
        this.body = body;
        return this;
    }

    public WorkflowStepConfig onFailure(WorkflowWebhookFailure onFailure) {
        this.onFailure = onFailure;
        return this;
    }

    public WorkflowStepConfig reason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getTemplateId() {
        return templateId;
    }

    public String getFrom() {
        return from;
    }

    public String getSubject() {
        return subject;
    }

    public String getReplyTo() {
        return replyTo;
    }

    public Boolean getIgnoreSendWindow() {
        return ignoreSendWindow;
    }

    public String getDuration() {
        return duration;
    }

    public String getUntil() {
        return until;
    }

    public String getOffset() {
        return offset;
    }

    public String getTime() {
        return time;
    }

    public String getEventName() {
        return eventName;
    }

    public String getTimeout() {
        return timeout;
    }

    public WorkflowRuleSet getFilter() {
        return filter;
    }

    public String getMatch() {
        return match;
    }

    public String getEmailStep() {
        return emailStep;
    }

    public List<WorkflowRule> getRules() {
        return rules;
    }

    public WorkflowLogicalOperator getOperator() {
        return operator;
    }

    public List<WorkflowRuleGroup> getGroups() {
        return groups;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public Boolean getSubscribed() {
        return subscribed;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public List<WorkflowSplitVariant> getVariants() {
        return variants;
    }

    public WorkflowSplitWinner getWinner() {
        return winner;
    }

    public String getUrl() {
        return url;
    }

    public WorkflowWebhookMethod getMethod() {
        return method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public Object getBody() {
        return body;
    }

    public WorkflowWebhookFailure getOnFailure() {
        return onFailure;
    }

    public String getReason() {
        return reason;
    }
}
