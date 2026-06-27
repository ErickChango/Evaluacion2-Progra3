package com.techevent.service;

import com.techevent.model.Evento;
import com.techevent.model.Patrocinador;
import com.techevent.repository.EventoRepository;
import com.techevent.repository.PatrocinadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatrocinadorService {

    private final PatrocinadorRepository patrocinadorRepository;
    private final EventoRepository eventoRepository;

    public List<Patrocinador> findAll() {
        return patrocinadorRepository.findAll();
    }

    public Patrocinador findById(Long id) {
        return patrocinadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patrocinador no encontrado con id: " + id));
    }

    public Patrocinador save(Patrocinador patrocinador) {
        // Resolver los eventos si se envían ids
        if (patrocinador.getEventos() != null && !patrocinador.getEventos().isEmpty()) {
            List<Evento> eventos = new ArrayList<>();
            for (Evento e : patrocinador.getEventos()) {
                Evento evento = eventoRepository.findById(e.getId())
                        .orElseThrow(() -> new RuntimeException("Evento no encontrado con id: " + e.getId()));
                eventos.add(evento);
            }
            patrocinador.setEventos(eventos);
        }
        return patrocinadorRepository.save(patrocinador);
    }

    public Patrocinador update(Long id, Patrocinador patrocinador) {
        Patrocinador existing = findById(id);
        existing.setEmpresa(patrocinador.getEmpresa());
        existing.setSector(patrocinador.getSector());
        existing.setMontoAporte(patrocinador.getMontoAporte());
        if (patrocinador.getEventos() != null) {
            List<Evento> eventos = new ArrayList<>();
            for (Evento e : patrocinador.getEventos()) {
                Evento evento = eventoRepository.findById(e.getId())
                        .orElseThrow(() -> new RuntimeException("Evento no encontrado con id: " + e.getId()));
                eventos.add(evento);
            }
            existing.setEventos(eventos);
        }
        return patrocinadorRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        patrocinadorRepository.deleteById(id);
    }

    // Consulta 4: Monto entre min y max, ordenado de mayor a menor
    public List<Patrocinador> findByMontoBetween(Double montoMin, Double montoMax) {
        return patrocinadorRepository.findByMontoAporteBetweenOrderByMontoAporteDesc(montoMin, montoMax);
    }
}
