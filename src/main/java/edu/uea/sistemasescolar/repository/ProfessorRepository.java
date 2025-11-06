package edu.uea.sistemasescolar.repository;

import edu.uea.sistemasescolar.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {}
