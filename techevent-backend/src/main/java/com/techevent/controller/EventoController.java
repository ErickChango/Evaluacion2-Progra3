package com.techevent.controller;

import com.techevent.model.Evento;
import com.techevent.service.EventoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EventoController {

    private final EventoService eventoService;

    @GetMapping
    public ResponseEntity<List<Evento>> getAll() {
        return ResponseEntity.ok(eventoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> getById(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Evento> create(@Valid @RequestBody Evento evento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventoService.save(evento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Evento> update(@PathVariable Long id, @Valid @RequestBody Evento evento) {
        return ResponseEntity.ok(eventoService.update(id, evento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eventoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tipo")
    public ResponseEntity<List<Evento>> getByTipo(@RequestParam String tipo) {
        return ResponseEntity.ok(eventoService.findByTipo(tipo));
    }

    @GetMapping("/filtro")
    public ResponseEntity<List<Evento>> getByCapacidadAndPonente(
            @RequestParam Integer capacidad,
            @RequestParam Long ponenteId) {
        return ResponseEntity.ok(eventoService.findByCapacidadAndPonente(capacidad, ponenteId));
    }

    @GetMapping("/ponente/{ponenteId}")
    public ResponseEntity<List<Evento>> getByPonenteOrderByFecha(@PathVariable Long ponenteId) {
        return ResponseEntity.ok(eventoService.findByPonenteOrderByFechaDesc(ponenteId));
    }
}
