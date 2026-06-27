package com.techevent.repository;

import com.techevent.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByTipoOrderByNombreAsc(String tipo);

    ////---------------------------JOINS---------------------------////

    List<Evento> findByCapacidadGreaterThanEqualAndPonenteId(Integer capacidad, Long ponenteId);

    List<Evento> findByPonenteIdOrderByFechaDesc(Long ponenteId);

    List<Evento> findByPonenteNombreContainingIgnoreCase(String nombrePonente);

    List<Evento> findByPonenteEspecialidadContainingIgnoreCase(String especialidad);
}
