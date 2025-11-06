package edu.uea.sistemasescolar.dto;

import lombok.Data;
import java.util.List;

@Data
public class TurmaDTO {
    private Long id;
    private String nome;
    private Long cursoId;
    private Long professorId;
    private List<Long> estudantesIds;
}
