import java.util.Scanner;

public class Exercicio27 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double valor = teclado.nextDouble();
        if (valor > 0) {
            System.out.println("Positivo");
        } else if (valor < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Zero");
        }
    }
}
