import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome = teclado.nextLine();
        int quantidade = teclado.nextInt();
        double preco = teclado.nextDouble();
        double total = quantidade * preco;
        double desconto;
        if (quantidade <= 5) {
            desconto = total * 0.02;
        } else if (quantidade > 5 && quantidade <= 10) {
            desconto = total * 0.03;
        } else {
            desconto = total * 0.05;
        }
        System.out.println(nome);
        System.out.printf("Total: R$ %.2f%n", total);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Total a pagar: R$ %.2f%n", total - desconto);
    }
}
