package io.sevk.types;

import java.util.List;
import java.util.Map;

public class BatchItemError {
    private String code;
    private String message;
    private Map<String, List<String>> fields;

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, List<String>> getFields() {
        return fields;
    }
}
