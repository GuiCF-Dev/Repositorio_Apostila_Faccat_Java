import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int quantidade = teclado.nextInt();
        if (quantidade < 12) {
            System.out.println(quantidade * 1.30);
        } else {
            System.out.println(quantidade * 1.00);
        }
    }
}
