package es.daw.pokemonleagueapi.service;

import es.daw.pokemonleagueapi.dto.PokemonUpdateRequest;
import es.daw.pokemonleagueapi.entity.Pokemon;
import es.daw.pokemonleagueapi.entity.Trainer;
import es.daw.pokemonleagueapi.exception.ResourceNotFoundException;
import es.daw.pokemonleagueapi.repository.PokemonRepository;
import es.daw.pokemonleagueapi.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final TrainerRepository trainerRepository;

    public List<Pokemon> listAll() {
        return pokemonRepository.findAll();
    }

    public Pokemon findById(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pokemon not found with id: " + id));
    }

    public List<Pokemon> findByTrainerId(Long trainerId) {
        if (!trainerRepository.existsById(trainerId)) {
            throw new ResourceNotFoundException("Trainer not found with id: " + trainerId);
        }
        return pokemonRepository.findByTrainerId(trainerId);
    }
    
    public Pokemon capture(Pokemon pokemon, Long trainerId) {
        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + trainerId));

        pokemon.setCaptureDate(LocalDate.now());
        trainer.addPokemon(pokemon);
        return pokemonRepository.save(pokemon);
    }

    public Pokemon train(Long id, PokemonUpdateRequest request) {
        Pokemon pokemon = findById(id);
        pokemon.setNickname(request.nickname());
        pokemon.setLevel(request.level());
        return pokemonRepository.save(pokemon);
    }

    public void release(Long id) {
        Pokemon pokemon = findById(id);
        pokemonRepository.delete(pokemon);
    }
}
