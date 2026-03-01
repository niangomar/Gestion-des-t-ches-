package com.unchk.controller;

import com.unchk.dto.TacheRequest;
import com.unchk.dto.TacheResponse;
import com.unchk.model.StatutTache;
import com.unchk.service.ITacheService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/taches")
public class TacheViewController {

    private final ITacheService tacheService;

    public TacheViewController(ITacheService tacheService) {
        this.tacheService = tacheService;
    }

    // ── GET /taches → tableau de bord ──────────────────────────
    @GetMapping
    public String index(Model model) {
        List<TacheResponse> taches = tacheService.listerToutesTaches();
        long enCours = taches.stream()
                .filter(t -> t.getStatut() == StatutTache.EN_COURS).count();
        long termine = taches.stream()
                .filter(t -> t.getStatut() == StatutTache.TERMINE).count();
        model.addAttribute("taches",          taches);
        model.addAttribute("nouvelleTache",  new TacheRequest());
        model.addAttribute("enCours",        enCours);
        model.addAttribute("termine",        termine);
        // ── Nom affiché dans la boîte de dialogue ──
        // Remplacez "Omar" par le vrai nom de l'utilisateur connecté
        model.addAttribute("nomUtilisateur", "Omar");
        return "taches";
    }

    // ── GET /taches/ajouter → affiche le formulaire ────────────
    @GetMapping("/ajouter")
    public String ajouterForm() {
        return "ajouter";
    }

    // ── POST /taches/ajouter → sauvegarde et redirige ──────────
    @PostMapping("/ajouter")
    public String ajouter(
            @RequestParam(value = "titre",       required = false) String titre,
            @RequestParam(value = "description", required = false) String description) {

        System.out.println("=== POST /taches/ajouter ===");
        System.out.println("titre : " + titre);

        if (titre == null || titre.trim().isEmpty()) {
            return "redirect:/taches";
        }

        TacheRequest request = new TacheRequest();
        request.setTitre(titre.trim());
        request.setDescription(description != null ? description.trim() : null);
        request.setStatut(StatutTache.EN_COURS);

        tacheService.creerTache(request);
        System.out.println("Tache créée !");
        return "redirect:/taches?ajout";
    }

    // ── GET /taches/modifier/{id} → formulaire modification ────
    @GetMapping("/modifier/{id}")
    public String modifierForm(@PathVariable Long id, Model model) {
        model.addAttribute("tache",   tacheService.getTacheParId(id));
        model.addAttribute("request", new TacheRequest());
        return "modifier";
    }

    // ── POST /taches/modifier/{id} → sauvegarde modification ───
    @PostMapping("/modifier/{id}")
    public String modifier(
            @PathVariable Long id,
            @RequestParam(value = "titre",       required = false) String titre,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "statut",      required = false) String statut) {

        System.out.println("=== POST /taches/modifier/" + id + " ===");

        TacheRequest request = new TacheRequest();
        request.setTitre(titre != null ? titre.trim() : "");
        request.setDescription(description != null ? description.trim() : null);

        try {
            request.setStatut(statut != null && !statut.isEmpty()
                    ? StatutTache.valueOf(statut)
                    : StatutTache.EN_COURS);
        } catch (IllegalArgumentException e) {
            request.setStatut(StatutTache.EN_COURS);
        }

        tacheService.modifierTache(id, request);
        return "redirect:/taches/modifier/" + id + "?succes";
    }

    // ── GET /taches/supprimer/{id} ──────────────────────────────
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        tacheService.supprimerTache(id);
        return "redirect:/taches?supprime";
    }

    // ── GET /taches/terminer/{id} ───────────────────────────────
    @GetMapping("/terminer/{id}")
    public String terminer(@PathVariable Long id) {
        tacheService.marquerCommeTerminee(id);
        return "redirect:/taches?termine";
    }
}