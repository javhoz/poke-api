package es.tubalcain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Pokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nickname;
    private String species;
    private int pokedexNumber;
    private int level = 1;
    
    private int hp;
    private int attack;
    private int defense;
    
    private boolean isShiny;
    private boolean isLegendary;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    @JsonIgnoreProperties("team")
    private Trainer trainer;

    @ManyToMany
    @JoinTable(
        name = "pokemon_types",
        joinColumns = @JoinColumn(name = "pokemon_id"),
        inverseJoinColumns = @JoinColumn(name = "type_id")
    )
    private Set<Type> types = new HashSet<>();
}
