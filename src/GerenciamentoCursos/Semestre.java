package GerenciamentoCursos;

import java.util.LinkedList;

public class Semestre {
    private LinkedList<Disciplina> disciplinas;

    public LinkedList<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(LinkedList<Disciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }
}
