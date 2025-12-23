package com.example.todomanager.dto;

import lombok.Data;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TodoResponse {

    private Long id;
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;
}
