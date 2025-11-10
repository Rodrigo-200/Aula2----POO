package Exercicio11;

import java.util.ArrayList;

public class Pokemon {
    private String nome;
    private double forca;
    private String tipo;
    private int level;
    private ArrayList<String> ataques;

    public Pokemon(String nome, String tipo, int level) {
        this.nome = nome;
        this.tipo = tipo;
        this.level = level;
        this.ataques = new ArrayList<>(4);
    }

    public double getForca() {
        return forca;
    }

    public void setForca(double forca) {
        this.forca = forca;
    }

    public ArrayList<String> getAtaques() {
        return ataques;
    }

    public void setAtaques(ArrayList<String> ataques) {
        this.ataques = ataques;
    }

    public void imprimirAtaques() {
        System.out.println("\n=== Ataques de " + nome + " ===");
        if (ataques.isEmpty()) {
            System.out.println("Nenhum ataque disponível.");
        } else {
            for (int i = 0; i < ataques.size(); i++) {
                System.out.println("Posição " + i + ": " + ataques.get(i));
            }
        }
    }

    public int encontrarPosicaoAtaque(String nomeAtaque) {
        for (int i = 0; i < ataques.size(); i++) {
            if (ataques.get(i).equalsIgnoreCase(nomeAtaque)) {
                return i;
            }
        }
        return -1; // Retorna -1 se não encontrar o ataque
    }

    public void mostrarAtaque(int posicao) {
        if (posicao >= 0 && posicao < ataques.size()) {
            System.out.println("Ataque na posição " + posicao + ": " + ataques.get(posicao));
        } else {
            System.out.println("Posição inválida! O Pokémon tem apenas " + ataques.size() + " ataques.");
        }
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "nome='" + nome + '\'' +
                ", forca=" + forca +
                ", tipo='" + tipo + '\'' +
                ", level=" + level +
                ", totalAtaques=" + ataques.size() +
                '}';
    }
}
