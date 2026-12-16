package es.daw.pokemonleagueapi.mapper;

import es.daw.pokemonleagueapi.dto.PokemonRequest;
import es.daw.pokemonleagueapi.dto.TrainerRequest;
import es.daw.pokemonleagueapi.dto.TrainerResponse;
import es.daw.pokemonleagueapi.entity.Pokemon;
import es.daw.pokemonleagueapi.entity.Trainer;
import org.springframework.stereotype.Component;

@Component
public class TrainerMapper {

    public TrainerResponse toDto(Trainer trainer) {
        return new TrainerResponse(
                trainer.getId(),
                trainer.getName(),
                trainer.getCity(),
                trainer.getPokemon().size());
    }

    public Trainer toModelEntity(TrainerRequest request) {
        return Trainer.builder()
                .name(request.name())
                .city(request.city().trim())
                .build();
    }
}
