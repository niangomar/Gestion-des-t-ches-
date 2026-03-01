package com.unchk.dto;

import com.unchk.model.StatutTache;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO de réception des données envoyées par le client (création / modification).
 *
 * Principe SRP : responsabilité unique de transporter les données en entrée.
 * Isole la couche présentation du modèle de domaine.
 */
@Data
public class TacheRequest {

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 255, message = "Le titre ne peut pas dépasser 255 caractères")
    private String titre;

    private String description;

    private StatutTache statut;
}
