package io.sevk.types;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public final class NullPreservingWriter {
    private NullPreservingWriter() {
    }

    /** Writes a value with its null fields kept. */
    public static <T> void write(JsonWriter out, TypeAdapter<T> adapter, T value) throws IOException {
        boolean serializeNulls = out.getSerializeNulls();
        out.setSerializeNulls(true);
        try {
            adapter.write(out, value);
        } finally {
            out.setSerializeNulls(serializeNulls);
        }
    }
}
