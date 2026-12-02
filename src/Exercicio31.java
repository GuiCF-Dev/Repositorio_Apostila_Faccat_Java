import java.util.Scanner;

public class Exercicio31 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Formam um triângulo");
        } else {
            System.out.println("Não formam um triângulo");
        }
    }
}
