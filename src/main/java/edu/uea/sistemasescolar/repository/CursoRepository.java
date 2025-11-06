package edu.uea.sistemasescolar.repository;

import edu.uea.sistemasescolar.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {}
