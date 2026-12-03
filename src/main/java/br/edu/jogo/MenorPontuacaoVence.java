package br.edu.jogo;
/** Variante de jogo: vence quem terminar com menor pontuação. */
public class MenorPontuacaoVence implements EstrategiaPontuacao {
    public ResultadoRodada contabilizar(Jogador a, Jogador b) {
        String vencedor = a.getPontos() == b.getPontos() ? "Empate"
                : a.getPontos() < b.getPontos() ? a.getNome() : b.getNome();
        return new ResultadoRodada(vencedor,a.getPontos(),b.getPontos(),"Menor pontuação vence");
    }
}
