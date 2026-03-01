package com.unchk.mapper;

import com.unchk.dto.TacheRequest;
import com.unchk.dto.TacheResponse;
import com.unchk.model.StatutTache;
import com.unchk.model.Tache;
import org.springframework.stereotype.Component;

/**
 * Mapper chargé de la conversion entre entités et DTOs.
 *
 * Principe SRP  : seule responsabilité = transformer les objets.
 * Principe DIP  : les couches supérieures dépendent de ce composant injectable.
 */
@Component
public class TacheMapper {

    /**
     * Convertit un DTO de requête en entité Tache.
     */
    public Tache toEntity(TacheRequest request) {
        Tache tache = new Tache();
        tache.setTitre(request.getTitre());
        tache.setDescription(request.getDescription());
        tache.setStatut(request.getStatut() != null ? request.getStatut() : StatutTache.EN_COURS);
        return tache;
    }

    /**
     * Convertit une entité Tache en DTO de réponse.
     */
    public TacheResponse toResponse(Tache tache) {
        TacheResponse response = new TacheResponse();
        response.setId(tache.getId());
        response.setTitre(tache.getTitre());
        response.setDescription(tache.getDescription());
        response.setStatut(tache.getStatut());
        response.setStatutLibelle(tache.getStatut().getLibelle());
        response.setDateCreation(tache.getDateCreation());
        response.setDateModification(tache.getDateModification());
        return response;
    }

    /**
     * Met à jour une entité existante à partir d'un DTO de requête.
     */
    public void updateEntityFromRequest(TacheRequest request, Tache tache) {
        tache.setTitre(request.getTitre());
        tache.setDescription(request.getDescription());
        if (request.getStatut() != null) {
            tache.setStatut(request.getStatut());
        }
    }
}
