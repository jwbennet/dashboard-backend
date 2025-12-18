package com.inpulsetech.dashboard.domain.todo;

import com.fasterxml.jackson.annotation.JsonAlias;

public record TodoList(String id, @JsonAlias("displayName") String name) {
}
