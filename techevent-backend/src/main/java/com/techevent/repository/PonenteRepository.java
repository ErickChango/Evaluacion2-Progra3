package com.techevent.repository;

import com.techevent.model.Ponente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PonenteRepository extends JpaRepository<Ponente, Long> {

    List<Ponente> findByEspecialidadContainingIgnoreCase(String keyword);

    List<Ponente> findByNombreContainingIgnoreCase(String nombre);

    ////---------------------------JOINS---------------------------////

    List<Ponente> findByEventosTipo(String tipo);

    List<Ponente> findByEventosCapacidadGreaterThanEqual(Integer capacidad);
}
