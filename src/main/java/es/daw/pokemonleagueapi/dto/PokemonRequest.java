package es.daw.pokemonleagueapi.dto;

import jakarta.validation.constraints.*;

public record PokemonRequest(

        @NotBlank(message = "The species is required")
        @Size(max = 50, message = "The species cannot exceed 50 characters")
        String species,

        @Size(max = 50, message = "The nickname cannot exceed 50 characters")
        String nickname,

        @NotNull(message = "The level is required")
        @Min(value = 1, message = "The minimum level is 1")
        @Max(value = 100, message = "The maximum level is 100")
        Integer level,

        @NotNull(message = "The trainer is required")
        Long trainerId) {
}