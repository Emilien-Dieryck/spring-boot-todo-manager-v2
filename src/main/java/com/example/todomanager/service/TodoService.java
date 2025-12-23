package com.example.todomanager.service;

import com.example.todomanager.dto.CreateTodoRequest;
import com.example.todomanager.dto.TodoResponse;
import com.example.todomanager.model.Todo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TodoService {

    private final List<Todo> repository = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public TodoResponse create(CreateTodoRequest request) {
        // Vérification explicite côté service
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }

        Todo todo = new Todo(
            idGenerator.getAndIncrement(),
            request.getTitle(),
            false,
            LocalDateTime.now()
        );
        repository.add(todo);
        return toDto(todo);
    }

    public List<TodoResponse> findAll() {
        return repository.stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    public TodoResponse findById(Long id) {
        Todo todo = repository.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Todo not found with id: " + id));
        return toDto(todo);
    }

    public TodoResponse complete(Long id) {
        Todo todo = repository.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Todo not found with id: " + id));
        todo.setCompleted(true);
        return toDto(todo);
    }

    public void delete(Long id) {
        Todo todo = repository.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Todo not found with id: " + id));
        repository.remove(todo);
    }

    private TodoResponse toDto(Todo todo) {
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
            todo.isCompleted(),
            todo.getCreatedAt()
        );
    }
}
