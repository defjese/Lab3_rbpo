package com.example.l2_rbpo.dto;

import java.time.Instant;

public record UserResponse(
        Long id,
        String username,
        String displayName,
        Instant createdAt
) {
}