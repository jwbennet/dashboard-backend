package com.inpulsetech.dashboard.domain.todo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TodoStatus {
    NOT_STARTED("notStarted", "Pending"),
    IN_PROGRESS("inProgress", "In Progress"),
    COMPLETED("completed", "Done"),
    WAITING_ON_OTHERS("waitingOnOthers", "Waiting on Others"),
    DEFERRED("deferred", "Deferred");

    private final String status;
    @JsonValue
    private final String label;

    TodoStatus(String status, String label) {
        this.status = status;
        this.label = label;
    }

    public String getStatus() {
        return status;
    }

    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static TodoStatus fromString(String value) {
        for (TodoStatus ts : TodoStatus.values()) {
            if (ts.status.equalsIgnoreCase(value)) {
                return ts;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }
}
