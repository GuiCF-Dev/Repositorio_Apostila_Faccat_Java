import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double horas = teclado.nextDouble();
        double valorHora = teclado.nextDouble();
        double salario = horas * valorHora;
        if (horas > 160) {
            salario += (horas - 160) * valorHora * 0.5;
        }
        System.out.println(salario);
    }
}
