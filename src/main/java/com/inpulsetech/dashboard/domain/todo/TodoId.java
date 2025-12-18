package com.inpulsetech.dashboard.domain.todo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;

public record TodoId(@JsonProperty @JsonValue String id) {

    @JsonCreator
    public TodoId {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Todo ID cannot be null or blank");
        }
    }

}
