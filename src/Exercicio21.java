import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int inicio = teclado.nextInt();
        int fim = teclado.nextInt();
        int duracao = fim - inicio;
        if (duracao <= 0) {
            duracao += 24;
        }
        System.out.println(duracao);
    }
}
