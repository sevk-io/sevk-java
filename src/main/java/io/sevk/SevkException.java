package io.sevk;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SevkException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int statusCode;
    private final String code;
    private final HashMap<String, List<String>> fields;
    private final Integer retryAfter;
    private final String responseBody;
    private final String details;

    public SevkException(String message, int statusCode, String code) {
        this(message, statusCode, code, Collections.emptyMap(), null);
    }

    public SevkException(String message, int statusCode, String code, Map<String, List<String>> fields, Integer retryAfter) {
        super(message);
        this.statusCode = statusCode;
        this.code = code;
        this.fields = fields != null ? new HashMap<>(fields) : new HashMap<>();
        this.retryAfter = retryAfter;
        this.responseBody = null;
        this.details = null;
    }

    public SevkException(
        String message,
        int statusCode,
        String code,
        Map<String, List<String>> fields,
        Integer retryAfter,
        String responseBody,
        JsonElement details
    ) {
        super(message);
        this.statusCode = statusCode;
        this.code = code;
        this.fields = fields != null ? new HashMap<>(fields) : new HashMap<>();
        this.retryAfter = retryAfter;
        this.responseBody = responseBody;
        this.details = details == null ? null : details.toString();
    }

    public SevkException(String message, int statusCode, String code, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
        this.code = code;
        this.fields = new HashMap<>();
        this.retryAfter = null;
        this.responseBody = null;
        this.details = null;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getCode() {
        return code;
    }

    public Map<String, List<String>> getFields() {
        return Collections.unmodifiableMap(fields);
    }

    public Integer getRetryAfter() {
        return retryAfter;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public JsonElement getDetails() {
        return details == null ? null : JsonParser.parseString(details);
    }

    public boolean isNotFound() {
        return statusCode == 404;
    }

    public boolean isUnauthorized() {
        return statusCode == 401;
    }

    public boolean isForbidden() {
        return statusCode == 403;
    }

    public boolean isBadRequest() {
        return statusCode == 400;
    }

    public boolean isConflict() {
        return statusCode == 409;
    }

    public boolean isValidationError() {
        return statusCode == 422;
    }

    public boolean isRateLimited() {
        return statusCode == 429;
    }

    public boolean isServerError() {
        return statusCode >= 500 && statusCode < 600;
    }
}
