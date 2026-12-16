package es.daw.pokemonleagueapi.controller;

import es.daw.pokemonleagueapi.dto.PokemonResponse;
import es.daw.pokemonleagueapi.dto.TrainerRequest;
import es.daw.pokemonleagueapi.dto.TrainerResponse;
import es.daw.pokemonleagueapi.entity.Trainer;
import es.daw.pokemonleagueapi.mapper.PokemonMapper;
import es.daw.pokemonleagueapi.mapper.TrainerMapper;
import es.daw.pokemonleagueapi.service.PokemonService;
import es.daw.pokemonleagueapi.service.TrainerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/trainers")
@RequiredArgsConstructor
public class TrainerRestController {

    private final TrainerService trainerService;
    private final TrainerMapper trainerMapper;
    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<TrainerResponse>> listAll() {
        List<TrainerResponse> response = new ArrayList<>();
        for (Trainer trainer : trainerService.listAll()) {
            response.add(trainerMapper.toDto(trainer));
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(trainerMapper.toDto(trainerService.findById(id)));
    }

    @GetMapping("/{id}/pokemon")
    public ResponseEntity<List<PokemonResponse>> findByEntrenadorId(@PathVariable("id") Long trainerId) {
        List<PokemonResponse> response = new ArrayList<>();
        pokemonService.findByTrainerId(trainerId)
                .forEach(pokemon -> response.add(pokemonMapper.toDto(pokemon)));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TrainerResponse> create(@Valid @RequestBody TrainerRequest request) {
        Trainer trainer = trainerMapper.toModelEntity(request);
        Trainer created = trainerService.create(trainer);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();

        return ResponseEntity.created(uri).body(trainerMapper.toDto(created));
    }
}
