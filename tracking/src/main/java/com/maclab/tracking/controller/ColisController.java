package com.maclab.tracking.controller;

import com.maclab.tracking.model.Colis;
import com.maclab.tracking.model.Etape;
import com.maclab.tracking.repository.ColisRepository;
import com.maclab.tracking.repository.EtapeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController // Dit à Spring que c'est une API (réponses en JSON)
@RequestMapping("/api/colis") // L'adresse de base : http://localhost:8080/api/colis
@CrossOrigin(origins = "http://localhost:5173") // Très important pour autoriser ton React (Vite)
public class ColisController {

    @Autowired
    private ColisRepository colisRepository;
    private EtapeRepository etapeRepository;


 @PostMapping("/{numeroSuivi}/etapes")
public Etape addEtape(@PathVariable String numeroSuivi, @RequestBody Etape etape) {
    System.out.println("Recherche du colis : " + numeroSuivi);
    
    return colisRepository.findByNumeroSuivi(numeroSuivi)
        .map(colis -> {
            System.out.println("Colis trouvé ! Liaison de l'étape...");
            etape.setColis(colis);
            etape.setDateHeure(LocalDateTime.now());
            
            colis.setLocalisationActuelle(etape.getLocalisation());
            colisRepository.save(colis);
            
            return etapeRepository.save(etape);
        })
        .orElseThrow(() -> {
            System.out.println("ERREUR : Colis non trouvé dans la base");
            return new RuntimeException("Colis introuvable");
        });
}


    // 1. Récupérer TOUS les colis
    @GetMapping
    public List<Colis> getAllColis() {
        return colisRepository.findAll();
    }

    // 2. Chercher UN colis par son numéro de suivi (ex: /api/colis/ML-2026-ABC)
    @GetMapping("/{numero}")
    public Optional<Colis> getColisByNumero(@PathVariable String numero) {
        return colisRepository.findByNumeroSuivi(numero);
    }

    // 3. Créer un nouveau colis (on l'utilisera pour tester)
    @PostMapping
    public Colis createColis(@RequestBody Colis colis) {
        return colisRepository.save(colis);
    }

    
}