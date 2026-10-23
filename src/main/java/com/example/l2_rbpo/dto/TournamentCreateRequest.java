package com.example.l2_rbpo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record TournamentCreateRequest(

        @NotBlank(message = "Название турнира обязательно")
        @Size(max = 100, message = "Название не должно превышать 100 символов")
        String name,

        @NotNull(message = "Лимит команд обязателен")
        @Min(value = 2, message = "Лимит команд должен быть не меньше 2")
        Integer teamLimit

) {
}