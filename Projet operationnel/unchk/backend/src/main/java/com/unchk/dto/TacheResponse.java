package com.unchk.dto;

import com.unchk.model.StatutTache;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO d'envoi des données de réponse vers le client.
 *
 * Principe SRP : responsabilité unique de transporter les données en sortie.
 * Permet de contrôler précisément ce qui est exposé via l'API.
 */
@Data
public class TacheResponse {

    private Long id;
    private String titre;
    private String description;
    private StatutTache statut;
    private String statutLibelle;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
