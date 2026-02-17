package es.tubalcain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String region;
    private int badgeCount;

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("trainer")
    private List<Pokemon> team = new ArrayList<>();
}
