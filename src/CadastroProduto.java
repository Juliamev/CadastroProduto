import java.util.Scanner;

public class CadastroProduto {

    public static void main(String[] args) {

        String nome;
        int quantidade;
        double preco;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        nome = scanner.nextLine();

        System.out.print("Digite a quantidade: ");
        quantidade = scanner.nextInt();

        System.out.print("Digite o preço: ");
        preco = scanner.nextDouble();

        System.out.println("\n--- PRODUTO CADASTRADO ---");

        System.out.println("Produto: " + nome);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preço: %.2f%n", preco);

    }
}