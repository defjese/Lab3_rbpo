package com.example.l2_rbpo.dto;

import java.util.List;

public record TeamResponse(
        Long id,
        String name,
        Long captainId,
        String captainUsername,
        List<Long> memberIds
) {
}