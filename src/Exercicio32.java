import java.util.Scanner;

public class Exercicio32 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String time1 = teclado.nextLine();
        String time2 = teclado.nextLine();
        int gols1 = teclado.nextInt();
        int gols2 = teclado.nextInt();
        if (gols1 > gols2) {
            System.out.println(time1);
        } else if (gols2 > gols1) {
            System.out.println(time2);
        } else {
            System.out.println("EMPATE");
        }
    }
}
