import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double nota1 = teclado.nextDouble();
        double nota2 = teclado.nextDouble();
        double nota3 = teclado.nextDouble();
        double mediaExercicios = teclado.nextDouble();
        double media = (nota1 + nota2 * 2 + nota3 * 3 + mediaExercicios) / 7;
        if (media >= 9) {
            System.out.println("A");
        } else if (media >= 7.5 && media < 9) {
            System.out.println("B");
        } else if (media >= 6 && media < 7.5) {
            System.out.println("C");
        } else {
            System.out.println("D");
        }
    }
}
