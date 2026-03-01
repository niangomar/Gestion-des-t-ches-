package com.unchk.service;

import com.unchk.dto.TacheRequest;
import com.unchk.dto.TacheResponse;

import java.util.List;

/**
 * Interface définissant le contrat du service de gestion des tâches.
 *
 * Principe DIP : le Controller dépend de cette abstraction, pas de l'implémentation.
 * Principe ISP : interface spécifique, limitée aux opérations nécessaires.
 * Principe OCP : on peut ajouter une nouvelle implémentation sans modifier cette interface.
 */
public interface ITacheService {

    /** Retourne toutes les tâches. */
    List<TacheResponse> listerToutesTaches();

    /** Retourne une tâche par son identifiant. */
    TacheResponse getTacheParId(Long id);

    /** Crée et persiste une nouvelle tâche. */
    TacheResponse creerTache(TacheRequest request);

    /** Met à jour une tâche existante. */
    TacheResponse modifierTache(Long id, TacheRequest request);

    /** Supprime une tâche par son identifiant. */
    void supprimerTache(Long id);

    /** Passe le statut d'une tâche à TERMINE. */
    TacheResponse marquerCommeTerminee(Long id);
}
