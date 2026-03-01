package com.unchk.service;

import com.unchk.dto.TacheRequest;
import com.unchk.dto.TacheResponse;
import com.unchk.exception.TacheNotFoundException;
import com.unchk.mapper.TacheMapper;
import com.unchk.model.StatutTache;
import com.unchk.model.Tache;
import com.unchk.repository.TacheRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du service de gestion des tâches.
 *
 * Principe SRP  : contient uniquement la logique métier des tâches.
 * Principe OCP  : extensible via l'interface ITacheService sans modifier cette classe.
 * Principe LSP  : substituable partout où ITacheService est attendu.
 * Principe DIP  : dépend des abstractions (repository injecté, interface implémentée).
 */
@Service
@RequiredArgsConstructor
@Transactional
public class TacheServiceImpl implements ITacheService {

    private final TacheRepository tacheRepository;
    private final TacheMapper     tacheMapper;

    // ── Lecture ────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<TacheResponse> listerToutesTaches() {
        return tacheRepository.findAllByOrderByDateCreationDesc()
                .stream()
                .map(tacheMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TacheResponse getTacheParId(Long id) {
        return tacheMapper.toResponse(trouverOuLancer(id));
    }

    // ── Écriture ───────────────────────────────────────

    @Override
    public TacheResponse creerTache(TacheRequest request) {
        Tache tache = tacheMapper.toEntity(request);
        return tacheMapper.toResponse(tacheRepository.save(tache));
    }

    @Override
    public TacheResponse modifierTache(Long id, TacheRequest request) {
        Tache tache = trouverOuLancer(id);
        tacheMapper.updateEntityFromRequest(request, tache);
        return tacheMapper.toResponse(tacheRepository.save(tache));
    }

    @Override
    public void supprimerTache(Long id) {
        tacheRepository.delete(trouverOuLancer(id));
    }

    @Override
    public TacheResponse marquerCommeTerminee(Long id) {
        Tache tache = trouverOuLancer(id);
        tache.setStatut(StatutTache.TERMINE);
        return tacheMapper.toResponse(tacheRepository.save(tache));
    }

    // ── Utilitaire privé ───────────────────────────────

    private Tache trouverOuLancer(Long id) {
        return tacheRepository.findById(id)
                .orElseThrow(() -> new TacheNotFoundException(
                        "Tâche introuvable avec l'id : " + id));
    }
}
