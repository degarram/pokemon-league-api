package es.daw.pokemonleagueapi.mapper;

import es.daw.pokemonleagueapi.dto.PokemonRequest;
import es.daw.pokemonleagueapi.dto.PokemonResponse;
import es.daw.pokemonleagueapi.entity.Pokemon;
import org.springframework.stereotype.Component;

@Component
public class PokemonMapper {

    public PokemonResponse toDto(Pokemon pokemon) {
        return new PokemonResponse(
                pokemon.getId(),
                pokemon.getSpecies(),
                pokemon.getNickname(),
                pokemon.getLevel(),
                pokemon.getCaptureDate(),
                pokemon.getTrainer().getName());
    }

    public Pokemon toModelEntity(PokemonRequest request) {
        return Pokemon.builder()
                .species(request.species().trim().toLowerCase())
                .nickname(request.nickname())
                .level(request.level())
                .build();
    }

}
