package br.edu.jogo;
/** Variante: vence quem tiver maior pontuação acumulada. */
public class MaiorPontuacaoVence implements EstrategiaPontuacao {
    public ResultadoRodada contabilizar(Jogador a, Jogador b) {
        String vencedor = a.getPontos() == b.getPontos() ? "Empate"
                : a.getPontos() > b.getPontos() ? a.getNome() : b.getNome();
        return new ResultadoRodada(vencedor,a.getPontos(),b.getPontos(),"Maior pontuação vence");
    }
}
