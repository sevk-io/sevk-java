package io.sevk.types;

public class CreateAudienceRequest {
    private String name;
    private String description;
    private AudienceVisibility visibility;

    public CreateAudienceRequest() {
    }

    public CreateAudienceRequest(String name) {
        this.name = name;
    }

    public CreateAudienceRequest name(String name) {
        this.name = name;
        return this;
    }

    public CreateAudienceRequest description(String description) {
        this.description = description;
        return this;
    }

    public CreateAudienceRequest visibility(AudienceVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public AudienceVisibility getVisibility() {
        return visibility;
    }
}
