package br.edu.jogo;
/** Modelo/domínio; Fachada coordena o acesso a este modelo. */
public class ModeloJogo {
    private final Jogador jogadorA, jogadorB;
    public ModeloJogo(Jogador jogadorA, Jogador jogadorB) {
        this.jogadorA=jogadorA; this.jogadorB=jogadorB;
    }
    public Jogador getJogadorA(){ return jogadorA; }
    public Jogador getJogadorB(){ return jogadorB; }
}
