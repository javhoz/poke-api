package es.tubalcain.controller;

import es.tubalcain.model.Pokemon;
import es.tubalcain.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
public class PokemonController {
    private final PokemonService pokemonService;

    @PostMapping
    public Pokemon createWild(@RequestBody Pokemon pokemon) {
        return pokemonService.createWildPokemon(pokemon);
    }

    @PostMapping("/capture/{trainerId}/{pokemonId}")
    public Pokemon capture(@PathVariable Long trainerId, @PathVariable Long pokemonId) {
        return pokemonService.capturePokemon(trainerId, pokemonId);
    }

    @DeleteMapping("/release/{trainerId}/{pokemonId}")
    public void release(@PathVariable Long trainerId, @PathVariable Long pokemonId) {
        pokemonService.releasePokemon(trainerId, pokemonId);
    }

    @PatchMapping("/{id}/level-up")
    public Pokemon levelUp(@PathVariable Long id) {
        return pokemonService.levelUp(id);
    }

    @PatchMapping("/{id}/evolve")
    public Pokemon evolve(@PathVariable Long id) {
        return pokemonService.evolve(id);
    }
}