package br.edu.jogo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class JogoFacadeTest {
 @Test void fachadaAtualizaPlacarEAcessaModeloIndiretamente(){
  var facade=new JogoFacade(new ModeloJogo(new Jogador("A",1),new Jogador("B",2)),new MaiorPontuacaoVence());
  facade.adicionarPontosA(5);
  assertEquals("A: 6 | B: 2",facade.placar());
  assertEquals("A",facade.encerrarRodada().vencedor());
 }
 @Test void fachadaPermiteTrocarStrategy(){
  var facade=new JogoFacade(new ModeloJogo(new Jogador("A",8),new Jogador("B",3)),new MaiorPontuacaoVence());
  assertEquals("A",facade.encerrarRodada().vencedor());
  facade.definirEstrategia(new MenorPontuacaoVence());
  assertEquals("B",facade.encerrarRodada().vencedor());
 }
}
