package entities;

public class Cliente {
    private String nome;
    private Double credito;
    public Cliente(String nome, Double credito) {
        this.nome = nome;
        this.credito = credito;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Double getCredito() {
        return credito;
    }
    public void setCredito(Double credito) {
        this.credito = credito;
    }
    @Override
    public String toString() {
        return "Cliente: " + nome + ", crédito de: " + credito;
    }    
    
} 