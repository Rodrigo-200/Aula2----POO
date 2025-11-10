package Exercicio11;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Criar vários Pokémons
        Pokemon pikachu = new Pokemon("Pikachu", "Elétrico", 25);
        Pokemon charizard = new Pokemon("Charizard", "Fogo/Voador", 36);
        Pokemon blastoise = new Pokemon("Blastoise", "Água", 36);
        Pokemon venusaur = new Pokemon("Venusaur", "Planta/Veneno", 32);

        // Preencher força dos Pokémons
        pikachu.setForca(55.0);
        charizard.setForca(84.0);
        blastoise.setForca(83.0);
        venusaur.setForca(82.0);

        // Criar e preencher ataques do Pikachu
        ArrayList<String> ataquesPikachu = new ArrayList<>();
        ataquesPikachu.add("Thunderbolt");
        ataquesPikachu.add("Quick Attack");
        ataquesPikachu.add("Iron Tail");
        ataquesPikachu.add("Electro Ball");
        pikachu.setAtaques(ataquesPikachu);

        // Criar e preencher ataques do Charizard
        ArrayList<String> ataquesCharizard = new ArrayList<>();
        ataquesCharizard.add("Flamethrower");
        ataquesCharizard.add("Dragon Claw");
        ataquesCharizard.add("Air Slash");
        ataquesCharizard.add("Fire Blast");
        charizard.setAtaques(ataquesCharizard);

        // Criar e preencher ataques do Blastoise
        ArrayList<String> ataquesBlastoise = new ArrayList<>();
        ataquesBlastoise.add("Hydro Pump");
        ataquesBlastoise.add("Ice Beam");
        ataquesBlastoise.add("Skull Bash");
        ataquesBlastoise.add("Aqua Tail");
        blastoise.setAtaques(ataquesBlastoise);

        // Criar e preencher ataques do Venusaur
        ArrayList<String> ataquesVenusaur = new ArrayList<>();
        ataquesVenusaur.add("Solar Beam");
        ataquesVenusaur.add("Sludge Bomb");
        ataquesVenusaur.add("Razor Leaf");
        ataquesVenusaur.add("Earthquake");
        venusaur.setAtaques(ataquesVenusaur);

        // Testar todos os métodos
        System.out.println("========== TESTE DOS POKÉMONS ==========\n");

        // Teste 1: Imprimir informações gerais
        System.out.println("=== Informações dos Pokémons ===");
        System.out.println(pikachu);
        System.out.println(charizard);
        System.out.println(blastoise);
        System.out.println(venusaur);

        // Teste 2: Imprimir todos os ataques
        System.out.println("\n\n=== TESTE: Imprimir Ataques ===");
        pikachu.imprimirAtaques();
        charizard.imprimirAtaques();
        blastoise.imprimirAtaques();
        venusaur.imprimirAtaques();

        // Teste 3: Encontrar posição de ataques específicos
        System.out.println("\n\n=== TESTE: Encontrar Posição de Ataque ===");
        int posicao1 = pikachu.encontrarPosicaoAtaque("Thunderbolt");
        System.out.println("Posição de 'Thunderbolt' em Pikachu: " + posicao1);
        
        int posicao2 = charizard.encontrarPosicaoAtaque("Dragon Claw");
        System.out.println("Posição de 'Dragon Claw' em Charizard: " + posicao2);
        
        int posicao3 = blastoise.encontrarPosicaoAtaque("Ice Beam");
        System.out.println("Posição de 'Ice Beam' em Blastoise: " + posicao3);
        
        int posicao4 = venusaur.encontrarPosicaoAtaque("Solar Beam");
        System.out.println("Posição de 'Solar Beam' em Venusaur: " + posicao4);

        // Teste com ataque que não existe
        int posicaoInvalida = pikachu.encontrarPosicaoAtaque("Hyper Beam");
        System.out.println("Posição de 'Hyper Beam' em Pikachu: " + posicaoInvalida + " (não encontrado)");

        // Teste 4: Mostrar ataque por posição
        System.out.println("\n\n=== TESTE: Mostrar Ataque por Posição ===");
        pikachu.mostrarAtaque(0);
        pikachu.mostrarAtaque(2);
        
        charizard.mostrarAtaque(1);
        charizard.mostrarAtaque(3);
        
        blastoise.mostrarAtaque(0);
        
        venusaur.mostrarAtaque(2);

        // Teste com posição inválida
        System.out.println("\nTeste com posição inválida:");
        pikachu.mostrarAtaque(10);

        // Teste 5: Testar getters
        System.out.println("\n\n=== TESTE: Getters ===");
        System.out.println("Força do Pikachu: " + pikachu.getForca());
        System.out.println("Força do Charizard: " + charizard.getForca());
        System.out.println("Ataques do Blastoise: " + blastoise.getAtaques());
        System.out.println("Ataques do Venusaur: " + venusaur.getAtaques());

        System.out.println("\n========== FIM DOS TESTES ==========");
    }
}
