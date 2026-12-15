package es.daw.pokemonleagueapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PokemonUpdateRequest(

        @Size(max = 50, message = "The nickname must not exceed 50 characters")
        String nickname,

        @NotNull(message = "The level is required")
        @Min(value = 1, message = "The minimum level is 1")
        @Max(value = 100, message = "The maximum level is 100")
        Integer level) {
}
