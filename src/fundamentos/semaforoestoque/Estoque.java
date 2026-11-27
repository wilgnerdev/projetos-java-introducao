package fundamentos.semaforoestoque;
import java.util.Scanner;

public class Estoque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nomeItem;
        System.out.println("Digite o nome do item: ");
        nomeItem = sc.nextLine();

        int quantidadeEstoque;
        System.out.println("Digite a quantidade de estoque disponível de " +nomeItem);
        quantidadeEstoque = sc.nextInt();

        int minimoEstoque;
        System.out.println("Digite a quantidade mínima de estoque para " + nomeItem+ " e veja a situação");
        minimoEstoque = sc.nextInt();

        String situacao;

        if (nomeItem.isBlank()) {
            System.out.println("Erro: informe o nome do item");
        } else if (quantidadeEstoque < 0) {
            System.out.println("Atenção: saldo negativo, conferir lançamentos");
        } else if (minimoEstoque < 0) {
            System.out.println("Erro: o mínimo não pode ser negativo");
        } else {
            if (quantidadeEstoque == 0) {
                situacao = "ZERADO";
            } else if (quantidadeEstoque < minimoEstoque) {
                situacao = "BAIXO";
            } else {
                situacao = "OK";
            }
            System.out.println("Item: " + nomeItem + " | Estoque: " + quantidadeEstoque + " | Mínimo: " + minimoEstoque + " | Situação: " + situacao);
        }
        sc.close();
    }
}
