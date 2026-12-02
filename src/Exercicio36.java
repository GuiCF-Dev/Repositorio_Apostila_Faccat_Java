import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int homem1 = teclado.nextInt();
        int homem2 = teclado.nextInt();
        int mulher1 = teclado.nextInt();
        int mulher2 = teclado.nextInt();
        int homemMaisVelho = homem1;
        int homemMaisNovo = homem2;
        if (homem2 > homem1) {
            homemMaisVelho = homem2;
            homemMaisNovo = homem1;
        }
        int mulherMaisVelha = mulher1;
        int mulherMaisNova = mulher2;
        if (mulher2 > mulher1) {
            mulherMaisVelha = mulher2;
            mulherMaisNova = mulher1;
        }
        System.out.println(homemMaisVelho + mulherMaisNova);
        System.out.println(homemMaisNovo * mulherMaisVelha);
    }
}
