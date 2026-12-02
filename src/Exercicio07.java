import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int anos = teclado.nextInt();
        int meses = teclado.nextInt();
        int dias = teclado.nextInt();
        System.out.println(anos * 365 + meses * 30 + dias);
    }
}
