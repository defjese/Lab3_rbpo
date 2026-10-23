package com.example.l2_rbpo.dto;

import com.example.l2_rbpo.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record TeamApplicationPatchRequest(

        @NotNull(message = "Необходимо указать статус")
        ApplicationStatus status

) {
}