package ReservasHotel;

import java.util.LinkedList;

public class Hotel {
    private String nome;
    private String endereco;

    private Cidade cidade;
    private Rede redePertence;
    private LinkedList<Quarto> quartos; 

    public Hotel() {
    }

    public LinkedList<Quarto> getQuartos() {
        return quartos;
    }

    public void setQuartos(LinkedList<Quarto> quartos) {
        this.quartos = quartos;
    }

    public Rede getRedePertence() {
        return redePertence;
    }

    public void setRedePertence(Rede redePertence) {
        this.redePertence = redePertence;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Cidade getCidade() {
        return cidade;
    }

    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }

}
