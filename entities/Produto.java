package entities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Produto {
    private String name;
    private Double valor;
    private Integer estoque;
    private Date validade;

    public Produto(String name, Double valor, Integer estoque, Date validade) {
        this.name = name;
        this.valor = valor;
        this.estoque = estoque;
        this.validade = validade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Date getValidade() {
        return validade;
    }

    public void setValidade(Date validade) {
        this.validade = validade;
    }

    public double valorTotal() {
        return this.valor * this.estoque;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Nome do produto: " + name + ", valor=" + valor + ", estoque=" + estoque + ", validade=" + sdf.format(validade)+ "e valor total de: " + valorTotal();
    }

}
