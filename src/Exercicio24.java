import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double salario = teclado.nextDouble();
        double vendas = teclado.nextDouble();
        double comissao;
        if (vendas <= 1500) {
            comissao = vendas * 0.03;
        } else {
            comissao = 1500 * 0.03 + (vendas - 1500) * 0.05;
        }
        System.out.println(salario + comissao);
    }
}
