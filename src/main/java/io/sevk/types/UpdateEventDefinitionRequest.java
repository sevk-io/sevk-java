package io.sevk.types;

import java.util.Map;

public class UpdateEventDefinitionRequest {
    private Map<String, EventDataType> schema;

    public UpdateEventDefinitionRequest(Map<String, EventDataType> schema) {
        this.schema = schema;
    }

    public Map<String, EventDataType> getSchema() {
        return schema;
    }
}
