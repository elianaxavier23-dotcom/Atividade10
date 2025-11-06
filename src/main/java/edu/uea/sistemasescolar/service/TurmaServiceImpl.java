package edu.uea.sistemasescolar.service;

import edu.uea.sistemasescolar.dto.TurmaDTO;
import edu.uea.sistemasescolar.model.*;
import edu.uea.sistemasescolar.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.*;
import jakarta.persistence.EntityNotFoundException;

@Service
public class TurmaServiceImpl implements TurmaService {
    private final TurmaRepository turmaRepo;
    private final CursoRepository cursoRepo;
    private final ProfessorRepository profRepo;
    private final EstudanteRepository estRepo;
    private final ModelMapper mapper;

    public TurmaServiceImpl(TurmaRepository turmaRepo, CursoRepository cursoRepo,
                            ProfessorRepository profRepo, EstudanteRepository estRepo,
                            ModelMapper mapper) {
        this.turmaRepo = turmaRepo; this.cursoRepo = cursoRepo; this.profRepo = profRepo; this.estRepo = estRepo; this.mapper = mapper;
    }

    @Override
    public TurmaDTO create(TurmaDTO dto) {
        Turma t = new Turma();
        t.setNome(dto.getNome());
        if (dto.getCursoId() != null) {
            Curso c = cursoRepo.findById(dto.getCursoId()).orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
            t.setCurso(c);
        }
        if (dto.getProfessorId() != null) {
            Professor p = profRepo.findById(dto.getProfessorId()).orElseThrow(() -> new EntityNotFoundException("Professor não encontrado"));
            t.setProfessor(p);
        }
        if (dto.getEstudantesIds() != null) {
            List<Estudante> studs = new ArrayList<>();
            for (Long id : dto.getEstudantesIds()) {
                studs.add(estRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Estudante não encontrado: " + id)));
            }
            t.setEstudantes(studs);
        }
        Turma saved = turmaRepo.save(t);
        return toDTO(saved);
    }

    @Override
    public TurmaDTO update(Long id, TurmaDTO dto) {
        Turma t = turmaRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Turma não encontrada"));
        t.setNome(dto.getNome());
        Turma saved = turmaRepo.save(t);
        return toDTO(saved);
    }

    @Override
    public void delete(Long id) { turmaRepo.deleteById(id); }

    @Override
    public TurmaDTO findById(Long id) { return toDTO(turmaRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Turma não encontrada"))); }

    @Override
    public List<TurmaDTO> findAll() {
        List<Turma> all = turmaRepo.findAll();
        List<TurmaDTO> out = new ArrayList<>();
        all.forEach(t -> out.add(toDTO(t)));
        return out;
    }

    private TurmaDTO toDTO(Turma t) {
        TurmaDTO dto = new TurmaDTO();
        dto.setId(t.getId());
        dto.setNome(t.getNome());
        if (t.getCurso() != null) dto.setCursoId(t.getCurso().getId());
        if (t.getProfessor() != null) dto.setProfessorId(t.getProfessor().getId());
        if (t.getEstudantes() != null) dto.setEstudantesIds(t.getEstudantes().stream().map(Estudante::getId).toList());
        return dto;
    }
}
