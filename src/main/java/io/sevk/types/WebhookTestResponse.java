package io.sevk.types;

public class WebhookTestResponse {
    private boolean success;
    private int status;
    private String statusText;
    private String message;

    public boolean getSuccess() {
        return success;
    }

    public int getStatus() {
        return status;
    }

    public String getStatusText() {
        return statusText;
    }

    public String getMessage() {
        return message;
    }
}
