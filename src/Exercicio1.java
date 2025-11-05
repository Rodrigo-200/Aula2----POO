public class Exercicio1 {
    public static int a = 1;
    public static int b = 2;

    public static void main(String[] args) {
        System.out.println("Soma utilizando variaveis globais: " + a + b);

        int a = 3, b = 3;
        System.out.println("Soma utilizando variaveis locais: " + soma(a, b));

        int resultadoDaSoma = soma(a, b);
        dobro(resultadoDaSoma);
    }

    public static int soma(int a, int b) {
        return a + b;
    }

    public static void dobro(int a) {
        System.out.println("Dobro: " + (a * 2));
    }
}
