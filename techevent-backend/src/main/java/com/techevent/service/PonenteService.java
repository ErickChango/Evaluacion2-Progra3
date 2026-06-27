package com.techevent.service;

import com.techevent.model.Ponente;
import com.techevent.repository.PonenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PonenteService {

    private final PonenteRepository ponenteRepository;

    public List<Ponente> findAll() {
        return ponenteRepository.findAll();
    }

    public Ponente findById(Long id) {
        return ponenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ponente no encontrado con id: " + id));
    }

    public Ponente save(Ponente ponente) {
        return ponenteRepository.save(ponente);
    }

    public Ponente update(Long id, Ponente ponente) {
        Ponente existing = findById(id);
        existing.setNombre(ponente.getNombre());
        existing.setEspecialidad(ponente.getEspecialidad());
        existing.setEmail(ponente.getEmail());
        existing.setAnosExperiencia(ponente.getAnosExperiencia());
        return ponenteRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        ponenteRepository.deleteById(id);
    }

    public List<Ponente> findByEspecialidadKeyword(String keyword) {
        return ponenteRepository.findByEspecialidadContainingIgnoreCase(keyword);
    }
}
