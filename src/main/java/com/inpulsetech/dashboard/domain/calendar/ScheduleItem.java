package com.inpulsetech.dashboard.domain.calendar;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.inpulsetech.dashboard.util.M365DateDeserializer;

import java.time.LocalDateTime;

public record ScheduleItem(
        String subject,
        @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime start,
        @JsonDeserialize(using = M365DateDeserializer.class) LocalDateTime end,
        ScheduleItemStatus status,
        String location,
        Boolean isMeeting,
        Boolean isRecurring,
        Boolean isPrivate,
        Boolean isException,
        Boolean isReminderSet
    ) {
}
