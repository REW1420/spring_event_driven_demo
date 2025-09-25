package com.example.spring_event_driven_demo.dto;

import jakarta.validation.constraints.NotBlank;

public record ProviderDto(
        @NotBlank String name,
        String email) {
}
