package es.tubalcain.service;


import es.tubalcain.model.Trainer;
import es.tubalcain.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerService {
    private final TrainerRepository trainerRepo;

    public Trainer createTrainer(Trainer trainer) {
        return trainerRepo.save(trainer);
    }

    public Trainer getTrainer(Long id) {
        return trainerRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Trainer not found"));
    }

    public List<Trainer> getAll() {
        return trainerRepo.findAll();
    }
}
