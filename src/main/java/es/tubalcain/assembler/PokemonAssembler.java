package es.tubalcain.assembler;


import es.tubalcain.dto.PokemonDTO;
import es.tubalcain.model.Pokemon;
import org.springframework.stereotype.Component;

@Component
public class PokemonAssembler {
    public PokemonDTO toDTO(Pokemon p) {
        if (p == null) return null;
        PokemonDTO dto = new PokemonDTO();
        dto.setId(p.getId());
        dto.setNickname(p.getNickname());
        dto.setSpecies(p.getSpecies());
        dto.setLevel(p.getLevel());
        dto.setHp(p.getHp());
        dto.setAttack(p.getAttack());
        dto.setDefense(p.getDefense());
        return dto;
    }
}