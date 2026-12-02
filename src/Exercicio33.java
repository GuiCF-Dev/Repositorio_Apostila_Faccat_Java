import java.util.Scanner;

public class Exercicio33 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        if (a == b) {
            System.out.println("Números iguais");
        } else if (a > b) {
            System.out.println("Primeiro é maior");
        } else {
            System.out.println("Segundo maior");
        }
    }
}
