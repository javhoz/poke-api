package es.tubalcain.controller;

import es.tubalcain.model.Trainer;
import es.tubalcain.model.Pokemon;
import es.tubalcain.service.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trainers")
@RequiredArgsConstructor
public class TrainerController {
    private final TrainerService trainerService;

    @PostMapping
    public Trainer create(@RequestBody Trainer trainer) {
        return trainerService.createTrainer(trainer);
    }

    @GetMapping("/{id}/team")
    public List<Pokemon> getTeam(@PathVariable Long id) {
        return trainerService.getTrainer(id).getTeam();
    }
}