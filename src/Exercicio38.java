import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int codigo = teclado.nextInt();
        if (codigo != 1234) {
            System.out.println("Usuário inválido!");
        } else {
            int senha = teclado.nextInt();
            if (senha != 9999) {
                System.out.println("senha incorreta");
            } else {
                System.out.println("Acesso permitido");
            }
        }
    }
}
