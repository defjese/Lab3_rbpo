package com.example.l2_rbpo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TeamPatchRequest(

        @Size(min = 1, max = 100, message = "Название должно содержать от 1 до 100 символов")
        String name,

        @Positive(message = "ID капитана должен быть положительным")
        Long captainId,

        List<@NotNull(message = "ID участника обязателен")
        @Positive(message = "ID участника должен быть положительным") Long> memberIds

) {
}