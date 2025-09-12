package GerenciamentoCursos;

public class Turma {
    private String nome;
    private Turma semestres;

    public Turma() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Turma getSemestres() {
        return semestres;
    }

    public void setSemestres(Turma semestres) {
        this.semestres = semestres;
    }
}
