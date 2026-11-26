package com.example.weblab2.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "Название задачи обязательно")
        @Size(max = 100, message = "Не более 100 символов")
        String title,

        @Min(value = 1, message = "Приоритет должен быть от 1 до 3")
        @Max(value = 3, message = "Приоритет должен быть от 1 до 3")
        int priority,

        boolean done
) {
}