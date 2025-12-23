package com.example.todomanager.model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Todo {

    private Long id;
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;
}
