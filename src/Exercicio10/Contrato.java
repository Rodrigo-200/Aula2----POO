package Exercicio10;

public class Contrato {
    private Equipa equipa;
    private Jogador jogador;
    private int anoInicio;
    private int anoFim;

    public Contrato(Equipa equipa, Jogador jogador, int anoInicio, int anoFim) {
        this.equipa = equipa;
        this.jogador = jogador;
        this.anoInicio = anoInicio;
        this.anoFim = anoFim;
    }

    public Equipa getEquipa() {
        return equipa;
    }

    public void setEquipa(Equipa equipa) {
        this.equipa = equipa;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public int getAnoInicio() {
        return anoInicio;
    }

    public void setAnoInicio(int anoInicio) {
        this.anoInicio = anoInicio;
    }

    public int getAnoFim() {
        return anoFim;
    }

    public void setAnoFim(int anoFim) {
        this.anoFim = anoFim;
    }

    @Override
    public String toString() {
        return "Contrato{" +
                "equipa=" + equipa.getNome() +
                ", jogador=" + jogador.getNome() +
                ", anoInicio=" + anoInicio +
                ", anoFim=" + anoFim +
                '}';
    }
}
