package edu.uea.sistemasescolar.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Curso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @OneToMany(mappedBy = "curso")
    private List<Turma> turmas;
    public Curso() {}
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getNome(){return nome;}
    public void setNome(String n){this.nome=n;}
}
