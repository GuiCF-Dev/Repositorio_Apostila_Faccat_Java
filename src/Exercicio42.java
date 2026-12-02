import java.util.Scanner;

public class Exercicio42 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int codigo = teclado.nextInt();
        int nascimento = teclado.nextInt();
        int ingresso = teclado.nextInt();
        int anoAtual = java.time.Year.now().getValue();
        int idade = anoAtual - nascimento;
        int tempo = anoAtual - ingresso;
        System.out.println("Código: " + codigo);
        System.out.println("Idade: " + idade);
        System.out.println("Tempo de trabalho: " + tempo);
        if (idade >= 65 || tempo >= 30 || (idade >= 60 && tempo >= 25)) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }
    }
}
