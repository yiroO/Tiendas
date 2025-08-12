package com.cloe.courier.util;

import com.nimbusds.jose.shaded.gson.TypeAdapter;
import com.nimbusds.jose.shaded.gson.stream.JsonReader;
import com.nimbusds.jose.shaded.gson.stream.JsonWriter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeAdapter extends TypeAdapter<LocalDateTime> {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /**
     * @param jsonWriter
     * @param localDateTime
     * @throws IOException
     */
    @Override
    public void write(JsonWriter jsonWriter, LocalDateTime localDateTime) throws IOException {
        jsonWriter.value(localDateTime != null ? localDateTime.format(formatter) : null);
    }

    /**
     * @param jsonReader
     * @return
     * @throws IOException
     */
    @Override
    public LocalDateTime read(JsonReader jsonReader) throws IOException {
        return jsonReader != null ? LocalDateTime.parse(jsonReader.nextString(), formatter) : null;
    }
}
