package com.techevent.controller;

import com.techevent.model.Ponente;
import com.techevent.service.PonenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ponentes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PonenteController {

    private final PonenteService ponenteService;

    @GetMapping
    public ResponseEntity<List<Ponente>> getAll() {
        return ResponseEntity.ok(ponenteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ponente> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ponenteService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Ponente> create(@Valid @RequestBody Ponente ponente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ponenteService.save(ponente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ponente> update(@PathVariable Long id, @Valid @RequestBody Ponente ponente) {
        return ResponseEntity.ok(ponenteService.update(id, ponente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ponenteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Ponente>> buscarPorEspecialidad(@RequestParam String especialidad) {
        return ResponseEntity.ok(ponenteService.findByEspecialidadKeyword(especialidad));
    }
}
