package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Cliente;
import entities.Produto;

public class Program {
    public static void main(String[] args) throws ParseException {
        Locale.setDefault(Locale.US);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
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
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    opcaoMenu = false;
                    break;
                default:
                    break;
            }
        }
            
            
            
        
       
        System.err.println("=== Lista de produtos cadastrados: ===");
        for (Produto produto : itens) {
            System.err.println(produto);
        }

        sc.close();
    }
}
