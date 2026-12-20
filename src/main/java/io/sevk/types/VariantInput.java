package io.sevk.types;

public class VariantInput {
    private String label;
    private String subject;
    private String body;
    private String senderName;

    public VariantInput() {
    }

    public VariantInput(String label) {
        this.label = label;
    }

    public VariantInput label(String label) {
        this.label = label;
        return this;
    }

    public VariantInput subject(String subject) {
        this.subject = subject;
        return this;
    }

    public VariantInput body(String body) {
        this.body = body;
        return this;
    }

    public VariantInput senderName(String senderName) {
        this.senderName = senderName;
        return this;
    }

    public String getLabel() {
        return label;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

    public String getSenderName() {
        return senderName;
    }
}
