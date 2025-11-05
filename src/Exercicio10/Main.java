package Exercicio10;

public class Main {
    public static void main(String[] args) {
        // Criar equipa
        Equipa benfica = new Equipa("SL Benfica", "Lisboa", "Roger Schmidt", "Liga Portugal");
        
        System.out.println("=== Equipa criada ===");
        System.out.println(benfica);
        
        // Contratar jogadores
        System.out.println("\n=== Contratando jogadores ===");
        benfica.contratarJogador("Cristiano Ronaldo", 40, "Avançado", 50000, 2024, 2026);
        benfica.contratarJogador("João Félix", 24, "Médio Ofensivo", 35000, 2024, 2027);
        benfica.contratarJogador("Rúben Dias", 27, "Defesa Central", 40000, 2024, 2028);
        benfica.contratarJogador("Diogo Costa", 24, "Guarda-Redes", 30000, 2024, 2029);
        
        // Ver todos os jogadores
        benfica.verTodosJogadores();
        
        // Ver contratos
        benfica.verContratos();
        
        // Ver jogador mais bem pago
        benfica.verJogadorMaisBemPago();
        
        // Ver encargo salarial
        benfica.verEncargoSalarial();
    }
}
