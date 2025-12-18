package com.inpulsetech.dashboard.controller;

import com.inpulsetech.dashboard.domain.todo.Todo;
import com.inpulsetech.dashboard.service.TodoService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @QueryMapping
    public Flux<Todo> todosDueToday() {
        return todoService.getTodosDueToday();
    }

    @SchemaMapping(typeName = "Todo", field="priorityLabel")
    public String getPriorityLabel(Todo todo) {
        return todo.priority().getLabel();
    }

    @SchemaMapping(typeName = "Todo", field="statusLabel")
    public String getStatusLabel(Todo todo) {
        return todo.status().getLabel();
    }

}
