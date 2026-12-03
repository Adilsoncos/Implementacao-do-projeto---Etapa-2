# Jogo — implementação com padrões de projeto

Projeto didático Java 17+ demonstrando **Facade**, **Strategy** e testes unitários JUnit 5.

## Requisitos do enunciado atendidos
1. **Acesso ao modelo via Fachada:** `JogoFacade` centraliza operações de pontuação, placar e encerramento. A camada cliente (`Main`) não manipula diretamente jogadores para executar essas operações.
2. **Apuração via Strategy:** `EstrategiaPontuacao` define contrato; `MaiorPontuacaoVence` e `MenorPontuacaoVence` representam duas regras testáveis, incluindo empate.
3. **História individual:** exemplo de história implementada e justificativa abaixo.
4. **Testes unitários:** classes em `src/test/java` cobrem vencedor A/B, empate, regras alternativas e fachada.

## História de usuário individual
> Como jogador, quero consultar o placar e encerrar a rodada de acordo com a regra selecionada, para saber quem venceu.

**Padrões:** Facade para acesso simplificado ao modelo; Strategy para trocar a política de apuração.

**Justificativa:** a fachada reduz acoplamento da interface ao domínio; Strategy torna regras de vitória intercambiáveis sem modificar o fluxo de encerramento.

## Diagrama textual
```text
Main -> JogoFacade -> ModeloJogo -> Jogador A / Jogador B
                    |
                    +-> EstrategiaPontuacao
                           +-> MaiorPontuacaoVence
                           +-> MenorPontuacaoVence
```

## Executar
Requer JDK 17 e Maven.

```bash
mvn test
mvn package
```

Para executar a demonstração:
```bash
java -cp target/classes br.edu.jogo.Main
```

## Observação importante
As duas estratégias de pontuação são **exemplos didáticos**. Adapte-as às regras reais do jogo descritas pelo professor (por exemplo, jogo em que maior pontuação ganha, menor pontuação ganha, pontuação por rodada ou desempate). A história de dobrar aposta da resposta anterior não foi incorporada aqui porque não há regra de jogo fornecida sobre aposta, saldo e limites; ela pode ser adicionada como história de integrante com testes próprios.
