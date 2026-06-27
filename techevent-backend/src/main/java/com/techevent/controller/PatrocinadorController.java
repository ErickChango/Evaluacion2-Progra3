package com.techevent.controller;

import com.techevent.model.Patrocinador;
import com.techevent.service.PatrocinadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patrocinadores")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PatrocinadorController {

    private final PatrocinadorService patrocinadorService;

    @GetMapping
    public ResponseEntity<List<Patrocinador>> getAll() {
        return ResponseEntity.ok(patrocinadorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patrocinador> getById(@PathVariable Long id) {
        return ResponseEntity.ok(patrocinadorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Patrocinador> create(@Valid @RequestBody Patrocinador patrocinador) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patrocinadorService.save(patrocinador));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patrocinador> update(@PathVariable Long id, @Valid @RequestBody Patrocinador patrocinador) {
        return ResponseEntity.ok(patrocinadorService.update(id, patrocinador));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        patrocinadorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/monto")
    public ResponseEntity<List<Patrocinador>> getByMontoBetween(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(patrocinadorService.findByMontoBetween(min, max));
    }
}
