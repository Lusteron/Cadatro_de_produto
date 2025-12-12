package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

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

        String resposta = "S";
        while (resposta.equalsIgnoreCase("S")) {
            System.err.println();
            System.err.print("Deseja alterar o valor de algum produto? (S/N)");
            resposta = sc.nextLine();
            if (!resposta.equalsIgnoreCase("S")) {
                break;
            }
            System.err.println("Informe o número do produto: ");
            int n1 = sc.nextInt() - 1;
            sc.nextLine();

            if (n1 < 0 || n1>= itens.size()) {
                System.err.println("Numero inválido!");
                continue;
            }
            Produto selecionado = itens.get(n1);
            System.err.print("Informe o novo valor: ");
            Double novoValor = sc.nextDouble();
            selecionado.setValor(novoValor);
            System.err.println("O produto " + selecionado.getName() + ", " + " teve seu valor alterado para: " + selecionado.getValor());
        }
        System.err.println("=== Lista de produtos cadastrados: ===");
        for (Produto produto : itens) {
            System.err.println(produto);
        }

        sc.close();
    }
}
