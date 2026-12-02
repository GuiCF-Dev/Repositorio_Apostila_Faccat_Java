import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String conta = teclado.next();
        double saldo = teclado.nextDouble();
        double debito = teclado.nextDouble();
        double credito = teclado.nextDouble();
        double saldoAtual = saldo - debito + credito;
        System.out.println("Conta: " + conta);
        System.out.println("Saldo atual: " + saldoAtual);
        if (saldoAtual >= 0) {
            System.out.println("Saldo Positivo");
        } else {
            System.out.println("Saldo Negativo");
        }
    }
}
