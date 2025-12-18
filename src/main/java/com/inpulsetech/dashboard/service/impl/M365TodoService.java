package com.inpulsetech.dashboard.service.impl;

import com.inpulsetech.dashboard.domain.todo.Todo;
import com.inpulsetech.dashboard.domain.todo.TodoList;
import com.inpulsetech.dashboard.service.TodoService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class M365TodoService implements TodoService {

    private final WebClient webClient;
    private final TodoService proxiedTodoService;

    public M365TodoService(@Qualifier("microsoftGraphWebClient") WebClient webClient, @Lazy TodoService todoService) {
        this.webClient = webClient;
        this.proxiedTodoService = todoService;
    }

    @Override
    public Flux<Todo> getTodosDueToday() {
        return proxiedTodoService.getTodoLists()
                .flatMap(todoList -> proxiedTodoService.getTodosForListDueToday(todoList.id()), 5);
    }

    @Override
    public Flux<TodoList> getTodoLists() {
        return webClient.get()
                .uri("/me/todo/lists")
                .exchangeToFlux(response -> response.bodyToFlux(TodoListResponse.class))
                .cache(Duration.ofHours(1))
                .flatMap(response -> Flux.fromIterable(response.value()));
    }

    @Override
    public Mono<String> getTodosForList(String listId) {
        return webClient.get()
                .uri("/me/todo/lists/{listId}/tasks", listId)
                .exchangeToMono(response -> response.bodyToMono(String.class));
    }

    @Override
    public Flux<Todo> getTodosForListDueToday(String listId) {
        return webClient.get()
                .uri("/me/todo/lists/{listId}/tasks?$filter=dueDateTime/dateTime ge '{startTime}' and dueDateTime/dateTime lt '{endTime}'", listId, LocalDateTime.now().with(LocalTime.MIN).format(DateTimeFormatter.ISO_DATE_TIME), LocalDateTime.now().with(LocalTime.MAX).format(DateTimeFormatter.ISO_DATE_TIME))
                .exchangeToFlux(response -> {
                    if(response.statusCode().is2xxSuccessful()) {
                        return response.bodyToFlux(TodoResponse.class);
                    } else {
                        return Flux.empty();
                    }
                })
                .flatMap(response -> Flux.fromIterable(response.value()))
                .cache(Duration.ofMinutes(1));
    }


    record TodoResponse(List<Todo> value) { }

    record TodoListResponse(List<TodoList> value) { }

}
