import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int anoAtual = teclado.nextInt();
        int nascimento = teclado.nextInt();
        if (anoAtual - nascimento >= 16) {
            System.out.println("Pode votar");
        } else {
            System.out.println("Não pode votar");
        }
    }
}
