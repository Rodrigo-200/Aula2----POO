package Exercicio10;

import java.util.ArrayList;
import java.util.LinkedList;

public class Equipa {
    private String nome;
    private String cidade;
    private String treinador;
    private String divisao;
    private ArrayList<Contrato> contratacoes;
    private LinkedList<Jogador> plantel;

    public Equipa(String nome, String cidade, String treinador, String divisao) {
        this.nome = nome;
        this.cidade = cidade;
        this.treinador = treinador;
        this.divisao = divisao;
        this.contratacoes = new ArrayList<>();
        this.plantel = new LinkedList<>();
    }

    public void contratarJogador(String nomeJogador, int idade, String posicao, double salario, int anoInicio, int anoFim) {
        Jogador jogador = new Jogador(nomeJogador, idade, posicao, salario);
        Contrato contrato = new Contrato(this, jogador, anoInicio, anoFim);
        
        contratacoes.add(contrato);
        plantel.add(jogador);
        
        System.out.println("Jogador " + nomeJogador + " contratado com sucesso!");
    }

    public void verTodosJogadores() {
        System.out.println("\n=== Plantel de " + nome + " ===");
        if (plantel.isEmpty()) {
            System.out.println("Nenhum jogador no plantel.");
        } else {
            for (Jogador jogador : plantel) {
                System.out.println(jogador);
            }
        }
    }

    public Jogador verJogadorMaisBemPago() {
        if (plantel.isEmpty()) {
            System.out.println("Nenhum jogador no plantel.");
            return null;
        }
        
        Jogador maisBemPago = plantel.get(0);
        for (Jogador jogador : plantel) {
            if (jogador.getSalario() > maisBemPago.getSalario()) {
                maisBemPago = jogador;
            }
        }
        
        System.out.println("\nJogador mais bem pago: " + maisBemPago);
        return maisBemPago;
    }

    public double verEncargoSalarial() {
        double totalSalarial = 0;
        for (Jogador jogador : plantel) {
            totalSalarial += jogador.getSalario();
        }
        
        System.out.println("\nEncargo salarial total de " + nome + ": " + totalSalarial + "€");
        return totalSalarial;
    }

    public void verContratos() {
        System.out.println("\n=== Contratos de " + nome + " ===");
        if (contratacoes.isEmpty()) {
            System.out.println("Nenhum contrato registrado.");
        } else {
            for (Contrato contrato : contratacoes) {
                System.out.println(contrato);
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getTreinador() {
        return treinador;
    }

    public void setTreinador(String treinador) {
        this.treinador = treinador;
    }

    public String getDivisao() {
        return divisao;
    }

    public void setDivisao(String divisao) {
        this.divisao = divisao;
    }

    public ArrayList<Contrato> getContratacoes() {
        return contratacoes;
    }

    public LinkedList<Jogador> getPlantel() {
        return plantel;
    }

    @Override
    public String toString() {
        return "Equipa{" +
                "nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", treinador='" + treinador + '\'' +
                ", divisao='" + divisao + '\'' +
                ", totalJogadores=" + plantel.size() +
                '}';
    }
}
