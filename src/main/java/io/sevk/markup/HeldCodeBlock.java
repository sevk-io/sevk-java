package io.sevk.markup;

final class HeldCodeBlock {
    final String source;
    final String attributes;
    final String code;

    HeldCodeBlock(String source, String attributes, String code) {
        this.source = source;
        this.attributes = attributes;
        this.code = code;
    }
}
