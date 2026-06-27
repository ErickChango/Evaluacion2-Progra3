package com.techevent.controller;

import com.techevent.model.PerfilPonente;
import com.techevent.service.PerfilPonenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles-ponente")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PerfilPonenteController {

    private final PerfilPonenteService perfilPonenteService;

    @GetMapping
    public ResponseEntity<List<PerfilPonente>> getAll() {
        return ResponseEntity.ok(perfilPonenteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerfilPonente> getById(@PathVariable Long id) {
        return ResponseEntity.ok(perfilPonenteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PerfilPonente> create(@Valid @RequestBody PerfilPonente perfilPonente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(perfilPonenteService.save(perfilPonente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilPonente> update(@PathVariable Long id, @Valid @RequestBody PerfilPonente perfilPonente) {
        return ResponseEntity.ok(perfilPonenteService.update(id, perfilPonente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        perfilPonenteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ponente/{ponenteId}")
    public ResponseEntity<PerfilPonente> getByPonenteId(@PathVariable Long ponenteId) {
        return ResponseEntity.ok(perfilPonenteService.findByPonenteId(ponenteId));
    }
}
