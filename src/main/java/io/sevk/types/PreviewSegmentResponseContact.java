package io.sevk.types;

import java.util.Map;

public class PreviewSegmentResponseContact extends ContactSummary {
    private Map<String, Object> data;

    public Map<String, Object> getData() {
        return data;
    }
}
