package com.techevent.repository;

import com.techevent.model.Patrocinador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatrocinadorRepository extends JpaRepository<Patrocinador, Long> {

    List<Patrocinador> findByMontoAporteBetweenOrderByMontoAporteDesc(Double montoMin, Double montoMax);

    List<Patrocinador> findBySectorContainingIgnoreCase(String sector);

    ////---------------------------JOINS---------------------------////

    List<Patrocinador> findByEventosNombreContainingIgnoreCase(String nombreEvento);

    List<Patrocinador> findByEventosTipo(String tipo);

    List<Patrocinador> findByEventosPonenteId(Long ponenteId);
}
