package com.example.l2_rbpo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record TournamentPatchRequest(

        @Size(min = 1, max = 100, message = "Название должно содержать от 1 до 100 символов")
        String name,

        @Min(value = 2, message = "Лимит команд должен быть не меньше 2")
        Integer teamLimit

) {
}