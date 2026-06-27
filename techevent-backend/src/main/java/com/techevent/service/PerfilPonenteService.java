package com.techevent.service;

import com.techevent.model.PerfilPonente;
import com.techevent.model.Ponente;
import com.techevent.repository.PerfilPonenteRepository;
import com.techevent.repository.PonenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerfilPonenteService {

    private final PerfilPonenteRepository perfilPonenteRepository;
    private final PonenteRepository ponenteRepository;

    public List<PerfilPonente> findAll() {
        return perfilPonenteRepository.findAll();
    }

    public PerfilPonente findById(Long id) {
        return perfilPonenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil de ponente no encontrado con id: " + id));
    }

    public PerfilPonente save(PerfilPonente perfilPonente) {
        // Verificar que el ponente existe
        Long ponenteId = perfilPonente.getPonente().getId();
        Ponente ponente = ponenteRepository.findById(ponenteId)
                .orElseThrow(() -> new RuntimeException("Ponente no encontrado con id: " + ponenteId));
        perfilPonente.setPonente(ponente);
        return perfilPonenteRepository.save(perfilPonente);
    }

    public PerfilPonente update(Long id, PerfilPonente perfilPonente) {
        PerfilPonente existing = findById(id);
        existing.setBiografia(perfilPonente.getBiografia());
        existing.setLinkedin(perfilPonente.getLinkedin());
        existing.setPaginaWeb(perfilPonente.getPaginaWeb());
        if (perfilPonente.getPonente() != null && perfilPonente.getPonente().getId() != null) {
            Long ponenteId = perfilPonente.getPonente().getId();
            Ponente ponente = ponenteRepository.findById(ponenteId)
                    .orElseThrow(() -> new RuntimeException("Ponente no encontrado con id: " + ponenteId));
            existing.setPonente(ponente);
        }
        return perfilPonenteRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        perfilPonenteRepository.deleteById(id);
    }

    public PerfilPonente findByPonenteId(Long ponenteId) {
        return perfilPonenteRepository.findByPonenteId(ponenteId)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado para el ponente con id: " + ponenteId));
    }
}
