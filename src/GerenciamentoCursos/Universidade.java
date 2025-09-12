package GerenciamentoCursos;

public class Universidade {
    //Atributos da classe
    private String nome;
    private String sigla;
    private String cnpj;

    //Atributos de associação
    private Professor diretorGeral;
    private Professor diretorEnsino;

    //Construtor
    public Universidade() {
    }

    //Métodos de acesso
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
