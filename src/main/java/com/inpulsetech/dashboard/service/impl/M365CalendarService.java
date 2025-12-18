package com.inpulsetech.dashboard.service.impl;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.inpulsetech.dashboard.domain.calendar.ScheduleItem;
import com.inpulsetech.dashboard.service.CalendarService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;

@Service
public class M365CalendarService implements CalendarService {

    private final WebClient webClient;

    public M365CalendarService(@Qualifier("microsoftGraphWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Flux<ScheduleItem> getSchedule(String principal, LocalDateTime start, LocalDateTime end) {
        return webClient.post()
                .uri("/me/calendar/getSchedule")
                .bodyValue(new ScheduleRequest(List.of(principal), new M365DateTime(start.format(DateTimeFormatter.ISO_DATE_TIME), ZoneId.systemDefault().getId()), new M365DateTime(end.format(DateTimeFormatter.ISO_DATE_TIME), ZoneId.systemDefault().getId())))
                .exchangeToFlux(response -> {
                    if(response.statusCode().is2xxSuccessful()) {
                        return response.bodyToFlux(ScheduleResponse.class);
                    } else {
                        return Flux.empty();
                    }
                })
                .flatMap(response -> Flux.fromIterable(response.value().stream().flatMap(scheduleDetail -> scheduleDetail.schedule().stream()).toList()));
    }

    @Override
    public Flux<ScheduleItem> getTodaysSchedule(String principal) {
        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime endOfDay = startOfDay.plusDays(1).minusSeconds(1);
        return getSchedule(principal, startOfDay, endOfDay);
    }

    record ScheduleResponse(Collection<ScheduleDetail> value) { }

    record ScheduleDetail(@JsonAlias("scheduleId") String id, @JsonAlias("scheduleItems") List<ScheduleItem> schedule) { }

    record ScheduleRequest(@JsonProperty("Schedules") List<String> schedules, @JsonProperty("StartTime") M365DateTime start, @JsonProperty("EndTime") M365DateTime end) {}

    record M365DateTime(String dateTime, String timeZone) { }

}
