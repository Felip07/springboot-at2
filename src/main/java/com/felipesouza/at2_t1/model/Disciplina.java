package com.felipesouza.at2_t1.model;

public class Disciplina {
    private Long id;
    private String nome;
    private String professor;

    public Disciplina() {}

    public Disciplina(Long id, String nome, String professor) {
        this.id = id;
        this.nome = nome;
        this.professor = professor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getProfessor() { return professor; }
    public void setProfessor(String professor) { this.professor = professor; }
}
