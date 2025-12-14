package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Cliente;
import entities.Pedido;
import entities.Produto;

public class Program {
    public static void main(String[] args) throws ParseException, InterruptedException  {
        Locale.setDefault(Locale.US);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        List<Cliente> clientes = new ArrayList<>();
        List<Pedido> pedidos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
       
        System.err.println("====== Cadastro de produto ======");
        System.err.print("Quantos produtos serão cadastrados? ");
        int nProdutos = sc.nextInt();
        sc.nextLine(); 
        List<Produto> itens = new ArrayList<>();

        for (int i = 0; i < nProdutos; i++) {
            System.err.println();
            System.err.println("=== Produto " + (i + 1) + " ===");
           
            System.err.print("Nome: ");
            String nome = sc.nextLine();

            System.err.print("Valor: ");
            double valor = sc.nextDouble();

            System.err.print("Estoque: ");
            int estoque = sc.nextInt();
            sc.nextLine();

            System.err.print("Informe a validade (dd/MM/yyyy): ");
            String dataDigitada = sc.nextLine();
            Date validade = sdf.parse(dataDigitada);   

            Produto produto = new Produto(nome, valor, estoque, validade);

            System.err.println("Produto cadastrado com sucesso!");
            System.err.println("O produto " + nome + ", de valor R$ " + valor + ", com estoque de " + estoque + " unidade(s)" + ", é valido até " + sdf.format(validade));
            itens.add(produto);

        }
        System.err.println("=== Lista de produtos cadastrados: ===");
        for (Produto produto : itens) {
            System.err.println(produto);
        }
        boolean opcaoMenu = true;
        while (opcaoMenu == true) {
            System.err.println(" === MENU ===");
            System.err.println("1 - Acesso aos opções do cadastro de produto: " + "\n2 - Acesso ao cadastro de cliente" + "\n3 - Efetuar pedido"+ "\n4 - Sair do progama");
            int opcao = sc.nextInt();
            
            switch (opcao) {
                case 1:
                    System.err.println("1 - Alterar o valor" + "\n2 - Alterar estoque" + "\n3 - Ajustar a validade");
                    int opcaoProduto = sc.nextInt();
                    switch (opcaoProduto) {
                        case 1:
                            System.err.println("Informe o número do produto: ");
                            int n1 = sc.nextInt() - 1;
                            sc.nextLine();
                            while (n1 < 0 || n1>= itens.size()) {
                                System.err.println("Numero inválido!");
                                System.err.print("Informe novamnete o número do produto: ");
                                n1 = sc.nextInt() - 1;
                            }
                            Produto selecionado = itens.get(n1);
                            System.err.print("Informe o novo valor: ");
                            Double novoValor = sc.nextDouble();
                            selecionado.setValor(novoValor);
                            System.err.println("O produto " + selecionado.getName() + ", " + " teve seu valor alterado para: " + selecionado.getValor());
                            System.err.println();

                            break; 
                        case 2:
                            System.err.println("Informe o número do produto: ");
                            int n2 = sc.nextInt() - 1;
                            sc.nextLine();
                            while (n2 < 0 || n2>= itens.size()) {
                                System.err.println("Numero inválido!");
                                System.err.print("Informe novamnete o número do produto: ");
                                n2 = sc.nextInt() - 1;
                            }
                            Produto selecionado2 = itens.get(n2);
                            System.err.print("Informe o novo estoque: ");
                            int novoEstoque = sc.nextInt();
                            selecionado2.setEstoque(novoEstoque);
                            System.err.println("O produto " + selecionado2.getName() + ", " + " teve seu estoque alterado para: " + selecionado2.getEstoque());
                             System.err.println();

                            break;
                        case 3:
                            System.err.println("Informe o número do produto: ");
                            int n3 = sc.nextInt() - 1;
                            sc.nextLine();
                            while (n3 < 0 || n3>= itens.size()) {
                                System.err.println("Numero inválido!");
                                System.err.print("Informe novamnete o número do produto: ");
                                n3 = sc.nextInt() - 1;
                            }
                            Produto selecionado3 = itens.get(n3);
                            System.err.print("Informe a nova validade (dd/MM/yyyy): ");
                            String novaValidade = sc.nextLine();
                            Date validadeFormatada = sdf.parse(novaValidade);
                            selecionado3.setValidade(validadeFormatada);
                            System.err.println("O produto " + selecionado3.getName() + ", " + " teve sua validade alterada para: " + sdf.format(selecionado3.getValidade()));
                            System.err.println();

                            break;
                        default:
                            break;
                    }
                    break;
                case 2:
                    System.err.println();
                    System.err.println("=== CADASTRO DE CLIENTE ===");
                    System.err.print("Informe o nome do cliente: ");
                    sc.nextLine();
                    String nome = sc.nextLine();
                    System.err.print("Informe o crédito do cliente: ");
                    double credito = sc.nextDouble();
                    Cliente cliente = new Cliente(nome, credito);

                    System.err.println("Cliente " + cliente.getNome() + " cadastrado com sucesso!");
                    System.err.println();
                    clientes.add(cliente);
                    break;
                case 3:
                    System.err.println();
                    System.err.println("=== EFETUAR PEDIDO ===");

                    if (clientes.isEmpty()) {
                        System.err.println("NENHUM CLIENTE CADASTRADO!");
                        System.err.println();
                        Thread.sleep(2000); 
                        continue;
                    }

                    if (itens.isEmpty()) {
                        System.err.println("Nenhum produto cadastrado.");
                        break;
                    }

                    // Listar clientes
                    System.err.println("Clientes disponíveis:");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.err.println((i + 1) + " - " + clientes.get(i).getNome());
                    }

                    System.err.print("Escolha o cliente: ");
                    int clienteEscolhido = sc.nextInt() - 1;

                    if (clienteEscolhido < 0 || clienteEscolhido >= clientes.size()) {
                        System.err.println("Cliente inválido.");
                        break;
                    }

                    Cliente clientePedido = clientes.get(clienteEscolhido);

                    // Listar produtos
                    System.err.println("\nProdutos disponíveis:");
                    for (int i = 0; i < itens.size(); i++) {
                        Produto p = itens.get(i);
                        System.err.println(
                            (i + 1) + " - " + p.getName() +
                            " | R$ " + p.getValor() +
                            " | Estoque: " + p.getEstoque()
                        );
                    }

                    System.err.print("Escolha o produto: ");
                    int produtoEscolhido = sc.nextInt() - 1;

                    if (produtoEscolhido < 0 || produtoEscolhido >= itens.size()) {
                        System.err.println("Produto inválido.");
                        break;
                    }

                    Produto produtoPedido = itens.get(produtoEscolhido);

                  
                    System.err.print("Informe a quantidade: ");
                    int qtd = sc.nextInt();

                    //validar se o credito é suficiente para fazer o pedido

                    if (produtoPedido.getValor() * qtd > clientePedido.getCredito()) {
                        System.err.println("Crédito insuficiente para realizar o pedido! Por favor, escolha outro produto.");
                        System.err.println();
                        break;
                    } else {
                        double total = produtoPedido.getValor() * qtd;
                        clientePedido.setCredito(clientePedido.getCredito() - total);
                        if (qtd > produtoPedido.getEstoque()) {
                            System.err.println("Estoque insuficiente.");
                            break;
                        }

                        produtoPedido.setEstoque(produtoPedido.getEstoque() - qtd);

                        Pedido pedido = new Pedido(clientePedido, produtoPedido, qtd);
                        pedidos.add(pedido);

                        System.err.println("Pedido realizado com sucesso!");
                        System.err.println(pedido);
                        System.err.println();
                        }
                    break;

                case 4:
                    opcaoMenu = false;
                    break;
                default:
                    break;
            }
        }
            
            
            
        
        if (pedidos.isEmpty()) {
            System.err.println("Nenhum pedido foi realizado :(");            
        } else {
            System.err.println("=== Lista de pedidos realizados ===");
            for (Pedido pedido : pedidos) {
            System.err.println(pedido);
        }

        }

       
        sc.close();
    }
}
