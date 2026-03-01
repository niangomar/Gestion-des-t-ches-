package com.unchk.repository;

import com.unchk.model.StatutTache;
import com.unchk.model.Tache;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository Spring Data JPA pour l'accès aux tâches en base.
 *
 * Principe ISP : expose uniquement les opérations réellement nécessaires.
 * Spring génère automatiquement l'implémentation à partir des noms de méthodes.
 */
@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {

    /** Toutes les tâches triées de la plus récente à la plus ancienne. */
    List<Tache> findAllByOrderByDateCreationDesc();

    /** Tâches filtrées par statut, triées par date de création décroissante. */
    List<Tache> findByStatutOrderByDateCreationDesc(StatutTache statut);
}
