package br.edu.jogo;
import java.util.Objects;
public class Jogador {
    private final String nome;
    private int pontos;
    public Jogador(String nome, int pontos) {
        this.nome = Objects.requireNonNull(nome);
        if (pontos < 0) throw new IllegalArgumentException("Pontos não podem ser negativos.");
        this.pontos = pontos;
    }
    public String getNome(){ return nome; }
    public int getPontos(){ return pontos; }
    public void adicionarPontos(int valor){
        if(valor < 0) throw new IllegalArgumentException("Valor inválido.");
        pontos += valor;
    }
}
