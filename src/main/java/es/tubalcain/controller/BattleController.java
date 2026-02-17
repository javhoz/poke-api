package es.tubalcain.controller;

import es.tubalcain.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/battles")
@RequiredArgsConstructor
public class BattleController {
    private final PokemonService pokemonService;

    @PostMapping
    public Map<String, Object> fight(@RequestBody Map<String, Long> ids) {
        return pokemonService.battle(ids.get("attackerId"), ids.get("defenderId"));
    }
}