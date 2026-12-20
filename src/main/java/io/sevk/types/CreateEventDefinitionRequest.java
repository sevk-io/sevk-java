package io.sevk.types;

import java.util.Map;

public class CreateEventDefinitionRequest {
    private String name;
    private Map<String, EventDataType> schema;

    public CreateEventDefinitionRequest(String name) {
        this.name = name;
    }

    public CreateEventDefinitionRequest schema(Map<String, EventDataType> schema) {
        this.schema = schema;
        return this;
    }

    public String getName() {
        return name;
    }

    public Map<String, EventDataType> getSchema() {
        return schema;
    }
}
