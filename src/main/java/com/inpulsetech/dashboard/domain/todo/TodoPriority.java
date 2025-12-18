package com.inpulsetech.dashboard.domain.todo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TodoPriority {
    LOW("low", "Low"),
    NORMAL("normal", "Normal"),
    HIGH("high", "High");

    private final String priority;
    @JsonValue
    private final String label;


    TodoPriority(String priority, String label) {
        this.priority = priority;
        this.label = label;
    }

    public String getPriority() {
        return priority;
    }

    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static TodoPriority fromString(String value) {
        for (TodoPriority ts : TodoPriority.values()) {
            if (ts.priority.equalsIgnoreCase(value)) {
                return ts;
            }
        }
        throw new IllegalArgumentException("Unknown priority: " + value);
    }
}
