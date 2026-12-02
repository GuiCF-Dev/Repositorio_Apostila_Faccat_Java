import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome = teclado.nextLine();
        double altura = teclado.nextDouble();
        String sexo = teclado.next();
        double peso;
        if (sexo.equalsIgnoreCase("M")) {
            peso = 72.7 * altura - 58;
        } else if (sexo.equalsIgnoreCase("F")) {
            peso = 62.1 * altura - 44.7;
        } else {
            System.out.println("Sexo inválido");
            return;
        }
        System.out.println(nome + ": " + peso);
    }
}
