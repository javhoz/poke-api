package es.tubalcain.service;

import es.tubalcain.model.*;
import es.tubalcain.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PokemonService {
    private final PokemonRepository pokemonRepo;
    private final TrainerRepository trainerRepo;

    @Transactional
    public Pokemon createWildPokemon(Pokemon pokemon) {
        return pokemonRepo.save(pokemon);
    }

    @Transactional
    public Pokemon capturePokemon(Long trainerId, Long pokemonId) {
        Trainer trainer = trainerRepo.findById(trainerId).orElseThrow();
        Pokemon pokemon = pokemonRepo.findById(pokemonId).orElseThrow();

        if (trainer.getTeam().size() >= 6) {
            throw new IllegalStateException("A trainer can only have 6 Pokémon!");
        }

        pokemon.setTrainer(trainer);
        return pokemonRepo.save(pokemon);
    }

    @Transactional
    public void releasePokemon(Long trainerId, Long pokemonId) {
        Pokemon pokemon = pokemonRepo.findById(pokemonId).orElseThrow();
        if (pokemon.getTrainer() != null && pokemon.getTrainer().getId().equals(trainerId)) {
            pokemon.setTrainer(null);
            pokemonRepo.save(pokemon);
        }
    }

    @Transactional
    public Pokemon levelUp(Long id) {
        Pokemon p = pokemonRepo.findById(id).orElseThrow();
        p.setLevel(p.getLevel() + 1);
        p.setHp(p.getHp() + 5 + (p.getLevel() / 2));
        p.setAttack(p.getAttack() + 3 + (p.getLevel() / 4));
        p.setDefense(p.getDefense() + 2 + (p.getLevel() / 4));
        return pokemonRepo.save(p);
    }

    @Transactional
    public Pokemon evolve(Long id) {
        Pokemon p = pokemonRepo.findById(id).orElseThrow();
        String species = p.getSpecies();
        int lvl = p.getLevel();

        if (species.equals("Pichu") && lvl >= 16) {
            p.setSpecies("Pikachu");
            p.setAttack(p.getAttack() + 20);
        } else if (species.equals("Pikachu") && lvl >= 30) {
            p.setSpecies("Raichu");
            p.setAttack(p.getAttack() + 30);
        }
        return pokemonRepo.save(p);
    }

    public Map<String, Object> battle(Long attackerId, Long defenderId) {
        Pokemon atk = pokemonRepo.findById(attackerId).orElseThrow();
        Pokemon def = pokemonRepo.findById(defenderId).orElseThrow();
        
        // Logic uses level and simple type advantage
        double multiplier = 1.0; // Simplified for this example
        double damage = (atk.getAttack() - def.getDefense() * 0.5) * (atk.getLevel() / 10.0) * multiplier;
        
        return Map.of(
            "winner", damage > 20 ? atk.getSpecies() : def.getSpecies(),
            "reason", "Damage calculation based on stats and level factor."
        );
    }
}