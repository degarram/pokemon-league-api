package es.daw.pokemonleagueapi.controller;

import es.daw.pokemonleagueapi.dto.PokemonRequest;
import es.daw.pokemonleagueapi.dto.PokemonResponse;
import es.daw.pokemonleagueapi.dto.PokemonUpdateRequest;
import es.daw.pokemonleagueapi.entity.Pokemon;
import es.daw.pokemonleagueapi.mapper.PokemonMapper;
import es.daw.pokemonleagueapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listAll() {
        List<PokemonResponse> response = new ArrayList<>();
        for (Pokemon pokemon : pokemonService.listAll()) {
            response.add(pokemonMapper.toDto(pokemon));
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<PokemonResponse> capture(@Valid @RequestBody PokemonRequest request) {
        Pokemon pokemon = pokemonMapper.toModelEntity(request);
        Pokemon captured = pokemonService.capture(pokemon, request.trainerId());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/pokemon
                .path("/{id}")                                       // .../pokemon/{id}
                .buildAndExpand(captured.getId())                   // .../pokemon/8
                .toUri();

        // If you want to return without the location header
        // return ResponseEntity.status(HttpStatus.CREATED).body(pokemonMapper.toDto(captured));

        return ResponseEntity.created(uri).body(pokemonMapper.toDto(captured));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PokemonResponse> train(@PathVariable Long id,
                                                    @Valid @RequestBody PokemonUpdateRequest request) {
        Pokemon trained = pokemonService.train(id, request.nickname(), request.level());
        return ResponseEntity.ok(pokemonMapper.toDto(trained));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> release(@PathVariable Long id) {
        pokemonService.release(id);
        return ResponseEntity.noContent().build();
    }
}
