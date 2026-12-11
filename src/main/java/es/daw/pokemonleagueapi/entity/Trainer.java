package es.daw.pokemonleagueapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @OneToMany(mappedBy = "trainer")
    @Builder.Default
    private List<Pokemon> pokemon = new ArrayList<>();

    public void addPokemon(Pokemon pokemon) {
        pokemon.setTrainer(this);
        this.pokemon.add(pokemon);
    }

    public void removePokemon(Pokemon pokemon) {
        this.pokemon.remove(pokemon);
        pokemon.setTrainer(null);
    }
}
