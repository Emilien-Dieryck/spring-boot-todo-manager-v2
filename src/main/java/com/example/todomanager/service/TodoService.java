package com.example.todomanager.service;

import com.example.todomanager.dto.CreateTodoRequest;
import com.example.todomanager.dto.TodoResponse;
import com.example.todomanager.exception.TodoNotFoundException;
import com.example.todomanager.model.Todo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {

    private final Map<Long, Todo> todos = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public TodoResponse create(CreateTodoRequest request) {
        Long id = idGenerator.incrementAndGet();

        Todo todo = new Todo(
            id,
            request.getTitle(),
            false,
            LocalDateTime.now()
        );

        todos.put(id, todo);
        return toResponse(todo);
    }

    public List<TodoResponse> findAll() {
        return todos.values().stream()
            .map(this::toResponse)
            .toList();
    }

    public TodoResponse findById(Long id) {
        Todo todo = getTodoOrThrow(id);
        return toResponse(todo);
    }

    public TodoResponse complete(Long id) {
        Todo todo = getTodoOrThrow(id);
        todo.setCompleted(true);
        return toResponse(todo);
    }

    public void delete(Long id) {
        if (todos.remove(id) == null) {
            throw new TodoNotFoundException(id);
        }
    }

    private Todo getTodoOrThrow(Long id) {
        Todo todo = todos.get(id);
        if (todo == null) {
            throw new TodoNotFoundException(id);
        }
        return todo;
    }

    private TodoResponse toResponse(Todo todo) {
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.isCompleted(),
            todo.getCreatedAt()
        );
    }
}
