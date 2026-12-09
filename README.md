# comex-leadtime-simulator-java

Simulador de previsão de entrega e lead time para processos de importação (COMEX), desenvolvido em Java puro aplicando padrões de projeto clássicos (GoF).

O projeto modela um fluxo real de compras internacionais: a partir da data de emissão da PO e dos prazos de cada etapa (câmbio, produção, embarque, frete internacional, desembaraço e entrega nacional), calcula a data prevista de chegada na fábrica, compara cenários e determina a data limite para emissão do pedido (simulação reversa).

## Por que cada padrão foi aplicado

| Padrão | Onde atua | Problema que resolve | Quando não aplicar |
| :--- | :--- | :--- | :--- |
| **Strategy** | `com.comex.leadtime.strategy` | Elimina `if/else` ou `switch` acoplados para decidir o prazo por cenário (`Otimista`, `Realista`, `Pessimista`), permitindo adicionar novos critérios de cálculo sem alterar o motor. | Quando há apenas uma regra fixa e sem variação prevista. |
| **Chain of Responsibility** | `com.comex.leadtime.chain` | Encadeia as etapas sequenciais da importação (`StageHandler`), acumulando datas e marcos de forma desacoplada; novas etapas (ex.: inspeção pré-embarque) entram na cadeia sem alterar o orquestrador. | Quando as etapas não são sequenciais ou dependem de um grafo complexo. |
| **Singleton** | `com.comex.leadtime.singleton` | `ModalPresetRegistry` mantém os presets imutáveis por modal (`MARITIME`, `AIR`, `COURIER`, `ROAD`) em uma única instância thread-safe. | Quando o estado for mutável por usuário/requisição ou gerenciado por container de DI (ex.: Spring). |
| **Facade** | `com.comex.leadtime.facade` | `LeadTimeSimulatorFacade` oferece uma API única (`simulate`, `simulateCustom`, `compareScenarios`) escondendo a montagem da cadeia, seleção de estratégia e cálculo reverso. | Quando o consumidor precisa controlar manualmente cada etapa interna. |

## Estrutura

```text
src/com/comex/leadtime/
  Main.java
  model/
    ProcessStage.java
    Scenario.java
    SimulationResult.java
    StageMilestone.java
    TransportModal.java
  strategy/
    ScenarioStrategy.java
    OptimisticStrategy.java
    RealisticStrategy.java
    PessimisticStrategy.java
  chain/
    StageHandler.java
  singleton/
    ModalPresetRegistry.java
  facade/
    LeadTimeSimulatorFacade.java
test/com/comex/leadtime/
  LeadTimeSimulatorTest.java
```

## Requisitos

- JDK 17 ou superior (zero dependências externas)

## Como compilar, executar e rodar os testes

No Windows (PowerShell):

```powershell
$src = Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName }
javac -d out $src
java -cp out com.comex.leadtime.Main
```

Para executar os testes unitários:

```powershell
$test = Get-ChildItem -Recurse -Filter *.java test | ForEach-Object { $_.FullName }
javac -cp out -d out $test
java -cp out com.comex.leadtime.LeadTimeSimulatorTest
```

## Exemplo de saída

```text
Referencia: TRANSFORMERBOARD H4 6.00 e 8.00 mm (Huisheng)
Emissao PO: 07/12/2026 | Prazo Alvo: 01/08/2027 | Cenario: Realista

#  Etapa                                     Responsavel           Dias  Marco
1  Emissao do Pedido (PO)                    Compras                  0  07/12/2026
2  Pagamento / Fechamento Cambio             Financeiro / Compras     3  10/12/2026
3  Producao e Prontidao da Carga             Fornecedor             150  09/05/2027
4  Coleta e Embarque na Origem               Agente de Carga          0  09/05/2027
5  Frete Internacional (Maritimo)            Armador / Agente        50  28/06/2027
6  Desembaraco Aduaneiro (Receita)           Despachante             15  13/07/2027
7  Transporte Rodoviario Nacional (Entrega)  Transportadora           0  13/07/2027

Lead Time Total: 218 dias (7,3 meses)
Previsao de Chegada: 13/07/2027 (+19 dias de folga)
Data Limite p/ Emitir PO: 26/12/2026
```