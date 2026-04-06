package com.maclab.tracking.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity 
@Table(name = "colis")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Colis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    
    @Column(unique = true , nullable = false)
    private String numeroSuivi;

    private String description;
    private String expediteur;
    private String destinataire;
    private String statut; 
    private String localisationActuelle;

    private LocalDateTime dateMiseAJour;

    @OneToMany(mappedBy = "colis", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Etape> etapes;

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        dateMiseAJour = LocalDateTime.now();
    }


}
