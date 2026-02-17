package es.tubalcain.config;

import es.tubalcain.model.*;
import es.tubalcain.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(TypeRepository typeRepo, PokemonRepository pokeRepo) {
        return args -> {
            Type fire = typeRepo.save(new Type(null, "Fire"));
            Type water = typeRepo.save(new Type(null, "Water"));
            Type grass = typeRepo.save(new Type(null, "Grass"));
            
            Pokemon charmander = new Pokemon();
            charmander.setSpecies("Charmander");
            charmander.setLevel(5);
            charmander.setAttack(52);
            charmander.setHp(39);
            charmander.setDefense(43);
            pokeRepo.save(charmander);
        };
    }
}
