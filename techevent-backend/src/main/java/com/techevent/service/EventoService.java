package com.techevent.service;

import com.techevent.model.Evento;
import com.techevent.model.Ponente;
import com.techevent.repository.EventoRepository;
import com.techevent.repository.PonenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;
    private final PonenteRepository ponenteRepository;

    public List<Evento> findAll() {
        return eventoRepository.findAll();
    }

    public Evento findById(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado con id: " + id));
    }

    public Evento save(Evento evento) {
        Long ponenteId = evento.getPonente().getId();
        Ponente ponente = ponenteRepository.findById(ponenteId)
                .orElseThrow(() -> new RuntimeException("Ponente no encontrado con id: " + ponenteId));
        evento.setPonente(ponente);
        return eventoRepository.save(evento);
    }

    public Evento update(Long id, Evento evento) {
        Evento existing = findById(id);
        existing.setNombre(evento.getNombre());
        existing.setTipo(evento.getTipo());
        existing.setFecha(evento.getFecha());
        existing.setCapacidad(evento.getCapacidad());
        if (evento.getPonente() != null && evento.getPonente().getId() != null) {
            Long ponenteId = evento.getPonente().getId();
            Ponente ponente = ponenteRepository.findById(ponenteId)
                    .orElseThrow(() -> new RuntimeException("Ponente no encontrado con id: " + ponenteId));
            existing.setPonente(ponente);
        }
        return eventoRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        eventoRepository.deleteById(id);
    }

    public List<Evento> findByTipo(String tipo) {
        return eventoRepository.findByTipoOrderByNombreAsc(tipo);
    }

    public List<Evento> findByCapacidadAndPonente(Integer capacidad, Long ponenteId) {
        return eventoRepository.findByCapacidadGreaterThanEqualAndPonenteId(capacidad, ponenteId);
    }

    public List<Evento> findByPonenteOrderByFechaDesc(Long ponenteId) {
        return eventoRepository.findByPonenteIdOrderByFechaDesc(ponenteId);
    }

    public List<Evento> findAllForReport() {
        return eventoRepository.findAll();
    }
}
