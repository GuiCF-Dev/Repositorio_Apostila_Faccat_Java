import java.util.Scanner;

public class Exercicio35 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double litros = teclado.nextDouble();
        String tipo = teclado.next();
        double total;
        if (tipo.equalsIgnoreCase("A")) {
            if (litros <= 20) {
                total = litros * 2.90 * 0.97;
            } else {
                total = litros * 2.90 * 0.95;
            }
        } else if (tipo.equalsIgnoreCase("G")) {
            if (litros <= 20) {
                total = litros * 3.30 * 0.96;
            } else {
                total = litros * 3.30 * 0.94;
            }
        } else {
            System.out.println("Combustível inválido");
            return;
        }
        System.out.printf("Total: R$ %.2f%n", total);
    }
}
