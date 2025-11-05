import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int nota;
        double media;
        String nomedoaluno;
        boolean aprovado;

        System.out.print("Digite a nota do aluno: ");
        nota = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        System.out.print("Digite o nome do aluno: ");
        nomedoaluno = scanner.nextLine();

        System.out.print("Digite a media do aluno: ");
        media = scanner.nextDouble();

        aprovado = nota >= 8 && media >= 8;
        System.out.println("O aluno " + nomedoaluno + " foi " + (aprovado ? "aprovado" : "reprovado"));

        int XMaXimo = 5; // notação pascalCase não é recomendada para variáveis
        int maximo = 10;
        System.out.println("maximo: " + maximo);

        int diaDoMes; // notação camelCase
        int dia_do_mes; // notação snake_case

        /*
            Exemplo de comentário de varias linhas
            Linha 2
            Linha 3
         */

        double celsius = 36.5;
        double fahrenheit = celsius * 9 / 5 + 32;
        System.out.println("Fahrenheit: " + fahrenheit);
        fahrenheit = celsius * (9 / 5) + 32;
        System.out.println("Fahrenheit: " + fahrenheit);

        // Exercicio 1
        System.out.println("Exercicio 1 - Somar 5 números inteiros");
        int soma = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite o inteiro " + i + ": ");
            int valor = scanner.nextInt();
            soma += valor;
        }
        System.out.println("Soma dos 5 números: " + soma);

        // Exercicio 2
        System.out.print("Digite o raio do círculo: ");
        double raio = scanner.nextDouble();
        double area = Math.PI * Math.pow(raio, 2);
        System.out.println(String.format("Área do circulo: %.2f", area));



        // -------------------------------------------------------------------- //

        /*
            Exercício 3: Escreva um programa que pergunte ao utilizador qual é a sua altura e peso,
            de modo a calcular o IMC, e dizer ao utilizador qual 0 valor e em que categoria se
            insere.
         */

        System.out.print("Digite a sua altura em metros (ex: 1.75): ");
        double altura = scanner.nextDouble();

        System.out.print("Digite o seu peso em kg (ex: 68.5): ");
        double peso = scanner.nextDouble();

        // Calcular IMC
        double imc = peso / Math.pow(altura, 2);

        // Determinar categoria
        String categoria;
        if (imc < 18.5) {
            categoria = "Abaixo do peso";
        } else if (imc < 25) {
            categoria = "Peso normal";
        } else if (imc < 30) {
            categoria = "Excesso de peso"; // Sobrepeso
        } else if (imc < 35) {
            categoria = "Obesidade grau I";
        } else if (imc < 40) {
            categoria = "Obesidade grau II";
        } else {
            categoria = "Obesidade grau III";
        }

        System.out.println(String.format("O seu IMC é: %.2f (%s)", imc, categoria));
        scanner.close();


        }

    // Exemplo de uma função
    public int somar (int a, int b){
        return a + b;
    }

    public void dobro(int a) {
        System.out.println(a * 2);
    }
}
