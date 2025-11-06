package edu.uea.sistemasescolar.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Turma {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;
    @ManyToOne
    @JoinColumn(name = "professor_id")
    private Professor professor;
    @ManyToMany
    @JoinTable(name = "turma_estudante",
        joinColumns = @JoinColumn(name="turma_id"),
        inverseJoinColumns = @JoinColumn(name="estudante_id"))
    private List<Estudante> estudantes;
    public Turma() {}
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getNome(){return nome;}
    public void setNome(String n){this.nome=n;}
    public Curso getCurso(){return curso;}
    public void setCurso(Curso c){this.curso=c;}
    public Professor getProfessor(){return professor;}
    public void setProfessor(Professor p){this.professor=p;}
    public java.util.List<Estudante> getEstudantes(){return estudantes;}
    public void setEstudantes(java.util.List<Estudante> e){this.estudantes=e;}
}
