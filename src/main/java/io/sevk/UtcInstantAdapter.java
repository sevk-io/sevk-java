package io.sevk;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

final class UtcInstantAdapter extends TypeAdapter<Instant> {
    @Override
    public Instant read(JsonReader reader) throws IOException {
        if (reader.peek() == JsonToken.NULL) {
            reader.nextNull();
            return null;
        }

        try {
            return Instant.parse(reader.nextString());
        } catch (DateTimeParseException error) {
            throw new JsonParseException("Expected an ISO timestamp", error);
        }
    }

    @Override
    public void write(JsonWriter writer, Instant value) throws IOException {
        if (value == null) {
            writer.nullValue();
            return;
        }

        writer.value(value.truncatedTo(ChronoUnit.MILLIS).toString());
    }
}
