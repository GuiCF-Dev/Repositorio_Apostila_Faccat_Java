public class Exercicio34 {
    public static void main(String[] args) {
        System.out.println("X   Y   Z   Resposta");
        testar(3, 2);
        testar(150, 3);
        testar(7, -1);
        testar(-2, 5);
        testar(50, 3);
    }

    static void testar(int x, int y) {
        int z = x * y + 5;
        char resposta;
        if (z <= 0) {
            resposta = 'A';
        } else if (z <= 100) {
            resposta = 'B';
        } else {
            resposta = 'C';
        }
        System.out.printf("%3d %3d %3d %c%n", x, y, z, resposta);
    }
}
