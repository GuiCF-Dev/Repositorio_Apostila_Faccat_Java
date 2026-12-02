import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double base = teclado.nextDouble();
        double altura = teclado.nextDouble();
        System.out.println(base * altura);
    }
}
