package io.sevk.types;

public class UpdateAudienceRequest {
    private String name;
    private String description;
    private AudienceVisibility visibility;

    public UpdateAudienceRequest name(String name) {
        this.name = name;
        return this;
    }

    public UpdateAudienceRequest description(String description) {
        this.description = description;
        return this;
    }

    public UpdateAudienceRequest visibility(AudienceVisibility visibility) {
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
