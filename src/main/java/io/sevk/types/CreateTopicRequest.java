package io.sevk.types;

public class CreateTopicRequest {
    private String audienceId;
    private String name;
    private String description;

    public CreateTopicRequest() {
    }

    public CreateTopicRequest(String audienceId, String name) {
        this.audienceId = audienceId;
        this.name = name;
    }

    public CreateTopicRequest audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public CreateTopicRequest name(String name) {
        this.name = name;
        return this;
    }

    public CreateTopicRequest description(String description) {
        this.description = description;
        return this;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
