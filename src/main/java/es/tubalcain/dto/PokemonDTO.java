package es.tubalcain.dto;

import lombok.Data;
import java.util.Set;

@Data
public class PokemonDTO {
    private Long id;
    private String nickname;
    private String species;
    private int level;
    private int hp;
    private int attack;
    private int defense;
    private Set<String> typeNames;
}