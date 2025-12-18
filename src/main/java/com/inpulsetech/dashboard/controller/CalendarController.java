package com.inpulsetech.dashboard.controller;

import com.inpulsetech.dashboard.domain.calendar.ScheduleItem;
import com.inpulsetech.dashboard.domain.calendar.ScheduleItemStatus;
import com.inpulsetech.dashboard.service.CalendarService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.security.Principal;
import java.util.Collection;

@Controller
public class CalendarController {

    private final CalendarService calendarService;

    public CalendarController(CalendarService calendarService) {
        this.calendarService = calendarService;
    }

    @QueryMapping
    public Flux<ScheduleItem> todaysSchedule(Principal principal, @Argument CalendarFilter filter) {
        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) principal;
        Flux<ScheduleItem> schedule = calendarService.getTodaysSchedule(token.getPrincipal().getAttribute("email"));
        if (filter != null && filter.statuses() != null && !filter.statuses().isEmpty()) {
            schedule = schedule.filter(item -> filter.statuses().contains(item.status()));
        }
        return schedule;
    }

    @SchemaMapping(typeName = "ScheduleItem", field = "statusLabel")
    public String getStatusLabel(ScheduleItem item) {
        return item.status().getLabel();
    }

    public record CalendarFilter(Collection<ScheduleItemStatus> statuses) { }

}
