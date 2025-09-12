package GerenciamentoCursos;

import java.util.LinkedList;

public class Curso {
    private String nome;
    private String descricao;
    
    private LinkedList<Semestre> semestres;
    
    public Curso() {
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LinkedList<Semestre> getSemestres() {
        return semestres;
    }

    public void setSemestres(LinkedList<Semestre> semestres) {
        this.semestres = semestres;
    }

    
}
