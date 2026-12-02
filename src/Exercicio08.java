import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int eleitores = teclado.nextInt();
        int brancos = teclado.nextInt();
        int nulos = teclado.nextInt();
        int validos = teclado.nextInt();
        if (eleitores > 0) {
            System.out.printf("Brancos: %.2f%%%n", brancos * 100.0 / eleitores);
            System.out.printf("Nulos: %.2f%%%n", nulos * 100.0 / eleitores);
            System.out.printf("Válidos: %.2f%%%n", validos * 100.0 / eleitores);
        }
    }
}
