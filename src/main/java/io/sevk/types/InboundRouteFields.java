package io.sevk.types;

public abstract class InboundRouteFields<T extends InboundRouteFields<T>> {
    private String name;
    private String pattern;
    private String target;
    private Integer priority;
    private Boolean enabled;

    protected InboundRouteFields() {
    }

    protected InboundRouteFields(String name, String pattern, String target) {
        this.name = name;
        this.pattern = pattern;
        this.target = target;
    }

    protected abstract T self();

    protected T name(String name) {
        this.name = name;
        return self();
    }

    protected T pattern(String pattern) {
        this.pattern = pattern;
        return self();
    }

    protected T target(String target) {
        this.target = target;
        return self();
    }

    public T priority(Integer priority) {
        this.priority = priority;
        return self();
    }

    public T enabled(Boolean enabled) {
        this.enabled = enabled;
        return self();
    }

    public String getName() {
        return name;
    }

    public String getPattern() {
        return pattern;
    }

    public String getTarget() {
        return target;
    }

    public Integer getPriority() {
        return priority;
    }

    public Boolean getEnabled() {
        return enabled;
    }
}
