import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double salario = teclado.nextDouble();
        double reajuste = teclado.nextDouble();
        System.out.println(salario + salario * reajuste / 100);
    }
}
