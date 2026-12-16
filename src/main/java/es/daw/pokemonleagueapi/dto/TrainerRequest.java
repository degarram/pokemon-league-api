package es.daw.pokemonleagueapi.dto;

import jakarta.validation.constraints.*;

public record TrainerRequest(

        @NotBlank(message = "The name is required")
        @Size(max = 50, message = "The name cannot exceed 50 characters")
        String name,

        @NotBlank(message = "The city is required")
        @Size(max = 50, message = "The city cannot exceed 50 characters")
        String city) {
}