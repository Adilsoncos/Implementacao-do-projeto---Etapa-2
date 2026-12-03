package br.edu.jogo;
import java.util.Objects;
/**
 * Fachada: oferece operações simples à camada de apresentação e oculta
 * o acesso direto aos objetos do modelo e à estratégia de apuração.
 */
public class JogoFacade {
    private final ModeloJogo modelo;
    private EstrategiaPontuacao estrategia;
    public JogoFacade(ModeloJogo modelo, EstrategiaPontuacao estrategia) {
        this.modelo=Objects.requireNonNull(modelo);
        this.estrategia=Objects.requireNonNull(estrategia);
    }
    public void adicionarPontosA(int pontos){ modelo.getJogadorA().adicionarPontos(pontos); }
    public void adicionarPontosB(int pontos){ modelo.getJogadorB().adicionarPontos(pontos); }
    public void definirEstrategia(EstrategiaPontuacao estrategia){ this.estrategia=Objects.requireNonNull(estrategia); }
    public ResultadoRodada encerrarRodada(){
        return estrategia.contabilizar(modelo.getJogadorA(),modelo.getJogadorB());
    }
    public String placar(){
        return modelo.getJogadorA().getNome()+": "+modelo.getJogadorA().getPontos()
             +" | "+modelo.getJogadorB().getNome()+": "+modelo.getJogadorB().getPontos();
    }
}
