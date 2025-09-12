package ReservasHotel;

import java.util.LinkedList;

public class Rede {
    private String nome;
    private LinkedList<String> hoteis;

    public Rede() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LinkedList<String> getHoteis() {
        return hoteis;
    }
    
    public void setHoteis(LinkedList<String> hoteis) {
        this.hoteis = hoteis;
    }
}
