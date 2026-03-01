package com.unchk.controller;

import com.unchk.dto.TacheRequest;
import com.unchk.dto.TacheResponse;
import com.unchk.service.ITacheService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST exposant les endpoints de gestion des tâches.
 *
 * Principe SRP : ne contient que la logique de présentation HTTP.
 * Principe DIP : dépend de l'interface ITacheService, pas de l'implémentation.
 *
 * ┌──────────────────────────────────────────────────────────────┐
 * │  GET    /api/taches               → lister toutes les tâches │
 * │  GET    /api/taches/{id}          → obtenir une tâche        │
 * │  POST   /api/taches               → créer une tâche          │
 * │  PUT    /api/taches/{id}          → modifier une tâche       │
 * │  DELETE /api/taches/{id}          → supprimer une tâche      │
 * │  PATCH  /api/taches/{id}/terminer → marquer comme terminée   │
 * └──────────────────────────────────────────────────────────────┘
 */
@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private final ITacheService tacheService;

    public TacheController(ITacheService tacheService) {
        this.tacheService = tacheService;
    }

    @GetMapping
    public ResponseEntity<List<TacheResponse>> listerToutesTaches() {
        return ResponseEntity.ok(tacheService.listerToutesTaches());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TacheResponse> getTacheParId(@PathVariable Long id) {
        return ResponseEntity.ok(tacheService.getTacheParId(id));
    }

    @PostMapping
    public ResponseEntity<TacheResponse> creerTache(@RequestBody TacheRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tacheService.creerTache(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TacheResponse> modifierTache(
            @PathVariable Long id,
            @RequestBody TacheRequest request) {
        return ResponseEntity.ok(tacheService.modifierTache(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerTache(@PathVariable Long id) {
        tacheService.supprimerTache(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/terminer")
    public ResponseEntity<TacheResponse> marquerCommeTerminee(@PathVariable Long id) {
        return ResponseEntity.ok(tacheService.marquerCommeTerminee(id));
    }
}