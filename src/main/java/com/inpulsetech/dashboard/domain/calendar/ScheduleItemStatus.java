package com.inpulsetech.dashboard.domain.calendar;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ScheduleItemStatus {
    FREE("free", "Free"),
    BUSY("busy", "Busy"),
    OUT_OF_OFFICE("oof", "Out of Office"),
    WORKING_ELSEWHERE("workingElsewhere", "Working Elsewhere"),
    TENTATIVE("tentative", "Tentative"),
    UNKNOWN("unknown", "Unknown");

    private final String status;
    @JsonValue
    private final String label;

    ScheduleItemStatus(String status, String label) {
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
    public static ScheduleItemStatus fromString(String value) {
        for (ScheduleItemStatus ts : ScheduleItemStatus.values()) {
            if (ts.status.equalsIgnoreCase(value)) {
                return ts;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }
}
