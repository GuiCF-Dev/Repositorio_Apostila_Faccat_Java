import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double morango = teclado.nextDouble();
        double maca = teclado.nextDouble();
        double valorMorango;
        double valorMaca;
        if (morango <= 5) {
            valorMorango = morango * 2.50;
        } else {
            valorMorango = morango * 2.20;
        }
        if (maca <= 5) {
            valorMaca = maca * 1.80;
        } else {
            valorMaca = maca * 1.50;
        }
        double total = valorMorango + valorMaca;
        if (morango + maca > 8 || total > 25) {
            total *= 0.90;
        }
        System.out.printf("Total: R$ %.2f%n", total);
    }
}
