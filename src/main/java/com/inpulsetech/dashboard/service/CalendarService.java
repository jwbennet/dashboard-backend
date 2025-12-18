package com.inpulsetech.dashboard.service;

import com.inpulsetech.dashboard.domain.calendar.ScheduleItem;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

public interface CalendarService {

    Flux<ScheduleItem> getSchedule(String principal, LocalDateTime start, LocalDateTime end);
    Flux<ScheduleItem> getTodaysSchedule(String principal);

}
