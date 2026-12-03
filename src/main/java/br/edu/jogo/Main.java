package br.edu.jogo;
public class Main {
    public static void main(String[] args) {
        ModeloJogo modelo = new ModeloJogo(new Jogador("Alice",12),new Jogador("Bruno",9));
        JogoFacade jogo = new JogoFacade(modelo,new MaiorPontuacaoVence());
        System.out.println(jogo.placar());
        ResultadoRodada resultado=jogo.encerrarRodada();
        System.out.println("Regra: "+resultado.descricao()+"; vencedor: "+resultado.vencedor());
        jogo.definirEstrategia(new MenorPontuacaoVence());
        System.out.println("Com regra alternativa: "+jogo.encerrarRodada().vencedor());
    }
}
