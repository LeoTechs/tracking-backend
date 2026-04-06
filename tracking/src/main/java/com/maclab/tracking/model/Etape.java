package com.maclab.tracking.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
public class Etape {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String localisation;

    private LocalDateTime dateHeure;

    /*Liaison de l'etape au colis   */
    @ManyToOne
    @JoinColumn(name="colis_id")
    @JsonIgnore
    private Colis colis ;

public void setColis(Colis colisReel) {
    this.colis = colisReel;
}

public Colis getColis() {
    return this.colis;
}
}
