package edu.uea.sistemasescolar.repository;

import edu.uea.sistemasescolar.model.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteRepository extends JpaRepository<Estudante, Long> {}
