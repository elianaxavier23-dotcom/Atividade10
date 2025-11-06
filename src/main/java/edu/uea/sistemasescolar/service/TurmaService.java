package edu.uea.sistemasescolar.service;

import edu.uea.sistemasescolar.dto.TurmaDTO;
import java.util.List;

public interface TurmaService {
    TurmaDTO create(TurmaDTO dto);
    TurmaDTO update(Long id, TurmaDTO dto);
    void delete(Long id);
    TurmaDTO findById(Long id);
    List<TurmaDTO> findAll();
}
