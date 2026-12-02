import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int carros = teclado.nextInt();
        double vendas = teclado.nextDouble();
        double salario = teclado.nextDouble();
        double comissao = teclado.nextDouble();
        System.out.println(salario + carros * comissao + vendas * 0.05);
    }
}
