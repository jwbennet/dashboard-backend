package com.inpulsetech.dashboard.service;

import com.inpulsetech.dashboard.domain.todo.Todo;
import com.inpulsetech.dashboard.domain.todo.TodoList;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TodoService {

    Flux<Todo> getTodosDueToday();
    Flux<TodoList> getTodoLists();
    Mono<String> getTodosForList(String listId);
    Flux<Todo> getTodosForListDueToday(String listId);

}
