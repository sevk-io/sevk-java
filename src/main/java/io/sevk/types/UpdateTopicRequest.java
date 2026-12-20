package io.sevk.types;

public class UpdateTopicRequest {
    private String name;
    private String description;
    public UpdateTopicRequest name(String name) {
        this.name = name;
        return this;
    }

    public UpdateTopicRequest description(String description) {
        this.description = description;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
