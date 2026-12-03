package br.edu.jogo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class EstrategiasPontuacaoTest {
 @Test void maiorPontuacaoDeclaraJogadorA(){
  var r=new MaiorPontuacaoVence().contabilizar(new Jogador("A",10),new Jogador("B",5));
  assertEquals("A",r.vencedor());
 }
 @Test void maiorPontuacaoDeclaraJogadorB(){
  var r=new MaiorPontuacaoVence().contabilizar(new Jogador("A",3),new Jogador("B",8));
  assertEquals("B",r.vencedor());
 }
 @Test void maiorPontuacaoDetectaEmpate(){
  var r=new MaiorPontuacaoVence().contabilizar(new Jogador("A",7),new Jogador("B",7));
  assertEquals("Empate",r.vencedor());
 }
 @Test void menorPontuacaoDeclaraJogadorComMenosPontos(){
  var r=new MenorPontuacaoVence().contabilizar(new Jogador("A",2),new Jogador("B",9));
  assertEquals("A",r.vencedor());
 }
 @Test void menorPontuacaoDetectaEmpate(){
  var r=new MenorPontuacaoVence().contabilizar(new Jogador("A",4),new Jogador("B",4));
  assertEquals("Empate",r.vencedor());
 }
}
