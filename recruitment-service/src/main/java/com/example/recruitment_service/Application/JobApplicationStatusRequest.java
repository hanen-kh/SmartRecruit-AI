package com.example.recruitment_service.Application;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record JobApplicationStatusRequest(
        @NotNull(message = "Le statut est obligatoire.")
        ApplicationStatus status,

        @Size(max = 1000, message = "La note ne doit pas dépasser 1000 caractères.")
        String note
) {
}
