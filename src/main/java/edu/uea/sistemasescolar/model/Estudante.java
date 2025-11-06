package edu.uea.sistemasescolar.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Estudante {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String matricula;
    @ManyToMany(mappedBy = "estudantes")
    private List<Turma> turmas;
    public Estudante() {}
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getNome(){return nome;}
    public void setNome(String n){this.nome=n;}
    public String getMatricula(){return matricula;}
    public void setMatricula(String m){this.matricula=m;}
}
