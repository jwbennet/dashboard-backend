package com.inpulsetech.dashboard.util;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.LocalDateTime;

public class M365DateDeserializer extends JsonDeserializer<LocalDateTime> {

    @Override
    public LocalDateTime deserialize(com.fasterxml.jackson.core.JsonParser p, com.fasterxml.jackson.databind.DeserializationContext ctxt)
            throws java.io.IOException {
        JsonNode node = p.getCodec().readTree(p);
        if(node.has("dateTime") && !node.get("dateTime").asText().trim().isEmpty()) {
            return LocalDateTime.parse(node.get("dateTime").asText());
        } else {
            return null;
        }
    }

}
