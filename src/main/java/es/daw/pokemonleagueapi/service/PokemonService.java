package es.daw.pokemonleagueapi.service;

import es.daw.pokemonleagueapi.entity.Pokemon;
import es.daw.pokemonleagueapi.exception.ResourceNotFoundException;
import es.daw.pokemonleagueapi.repository.PokemonRepository;
import es.daw.pokemonleagueapi.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}
