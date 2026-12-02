public class Exercicio43 {
    public static void main(String[] args) {
        System.out.println("A B C Resultado");
        testar(1, 2, 3);
        testar(3, 4, 5);
        testar(2, 2, 4);
        testar(4, 4, 4);
        testar(5, 3, 3);
    }

    static void testar(int a, int b, int c) {
        String mensagem;
        if (a < b + c && b < a + c && c < a + b) {
            if (a == b && b == c) {
                mensagem = "Triângulo Equilátero";
            } else if (a == b || b == c || a == c) {
                mensagem = "Triângulo Isósceles";
            } else {
                mensagem = "Triângulo Escaleno";
            }
        } else {
            mensagem = "Não é possível formar um triângulo";
        }
        System.out.println(a + " " + b + " " + c + " " + mensagem);
    }
}
