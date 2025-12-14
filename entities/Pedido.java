package entities;

public class Pedido {

    private Cliente cliente;
    private Produto produto;
    private int quantidade;

    public Pedido(Cliente cliente, Produto produto, int quantidade) {
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double getTotal() {
        return produto.getValor() * quantidade;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        return "Pedido Cliente=" + cliente.getNome() +
               ", Produto=" + produto.getName() +
               ", Quantidade=" + quantidade +
               ", Total=R$ " + getTotal() ;
    }
}
