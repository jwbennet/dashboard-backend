package com.inpulsetech.dashboard.domain.todo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.inpulsetech.dashboard.util.M365DateDeserializer;

import java.time.LocalDateTime;
import java.util.Collection;

public record Todo(
        TodoId id,
        String title,
        @JsonAlias("importance") TodoPriority priority,
        TodoStatus status,
        @JsonDeserialize(using = BodyDeserializer.class) String body,
        Collection<String> categories,
        @JsonAlias("createdDateTime") LocalDateTime created,
        @JsonAlias("lastModifiedDateTime") LocalDateTime lastModified,
        @JsonAlias("completedDateTime") @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime completed,
        @JsonAlias("dueDateTime") @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime due,
        @JsonAlias("startDateTime") @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime start,
        @JsonAlias("reminderDateTime") @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime reminder,
        Boolean isReminderOn,
        Boolean hasAttachments
) {

    public static class BodyDeserializer extends JsonDeserializer<String> {
        @Override
        public String deserialize(com.fasterxml.jackson.core.JsonParser p, com.fasterxml.jackson.databind.DeserializationContext ctxt)
                throws java.io.IOException {
            JsonNode node = p.getCodec().readTree(p);
            if(node.has("content") && !node.get("content").asText().trim().isEmpty()) {
                return node.get("content").asText();
            } else {
                return null;
            }
        }
    }

}
