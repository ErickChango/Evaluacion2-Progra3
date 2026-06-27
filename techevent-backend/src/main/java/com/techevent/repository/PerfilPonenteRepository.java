package com.techevent.repository;

import com.techevent.model.PerfilPonente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerfilPonenteRepository extends JpaRepository<PerfilPonente, Long> {

    ////---------------------------JOINS---------------------------////

    Optional<PerfilPonente> findByPonenteId(Long ponenteId);

    Optional<PerfilPonente> findByPonenteEmail(String email);

    List<PerfilPonente> findByPonenteEspecialidadContainingIgnoreCase(String especialidad);
}
