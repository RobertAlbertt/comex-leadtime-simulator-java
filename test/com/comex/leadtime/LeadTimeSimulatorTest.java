package com.comex.leadtime;
import com.comex.leadtime.chain.StageHandler;
import com.comex.leadtime.facade.LeadTimeSimulatorFacade;
import com.comex.leadtime.model.*;
import com.comex.leadtime.strategy.ScenarioStrategy;
import java.time.LocalDate;
import java.util.*;
public class LeadTimeSimulatorTest {
 public static void main(String[] args) {
  shouldCalculateRealisticScenarioAndReverseDate(); shouldCompareAllThreeScenariosConsistently();
  shouldAllowAddingStageToChainWithoutChangingOrchestrator(); shouldAllowCustomStrategyWithoutChangingChain();
  System.out.println("Todos os testes passaram (4/4).");
 }
 private static void shouldCalculateRealisticScenarioAndReverseDate() {
  LeadTimeSimulatorFacade facade=new LeadTimeSimulatorFacade();
  SimulationResult result=facade.simulate("PO-TEST-01","Huisheng",TransportModal.MARITIME,
   LocalDate.of(2026,12,7),LocalDate.of(2027,8,1),Scenario.REALISTIC);
  assertEquals(218,result.totalDays(),"Lead time realista maritimo");
  assertEquals(LocalDate.of(2027,7,13),result.expectedArrival(),"Data de chegada prevista");
  assertEquals(19L,result.slackDays(),"Folga em dias");
  assertEquals(LocalDate.of(2026,12,26),result.latestOrderDate(),"Data limite para emitir PO");
 }
 private static void shouldCompareAllThreeScenariosConsistently() {
  Map<Scenario,SimulationResult> c=new LeadTimeSimulatorFacade().compareScenarios("PO-TEST-02","Huisheng",
   TransportModal.MARITIME,LocalDate.of(2026,12,7),LocalDate.of(2027,8,1));
  assertEquals(192,c.get(Scenario.OPTIMISTIC).totalDays(),"Cenario otimista");
  assertEquals(218,c.get(Scenario.REALISTIC).totalDays(),"Cenario realista");
  assertEquals(278,c.get(Scenario.PESSIMISTIC).totalDays(),"Cenario pessimista");
 }
 private static void shouldAllowAddingStageToChainWithoutChangingOrchestrator() {
  List<ProcessStage> stages=List.of(new ProcessStage("Emissao PO","Compras",0,0,0),
   new ProcessStage("Producao","Fornecedor",20,30,40),new ProcessStage("Inspecao Pre-Embarque","Qualidade",3,5,7),
   new ProcessStage("Frete Aereo","Agente",5,7,10));
  SimulationResult r=new LeadTimeSimulatorFacade().simulateCustom("PO-TEST-03","Fornecedor X",stages,
   LocalDate.of(2026,12,1),LocalDate.of(2027,1,20),Scenario.REALISTIC);
  assertEquals(42,r.totalDays(),"Soma com etapa extra na cadeia");
  assertEquals(4,r.milestones().size(),"Quantidade de marcos gerados");
  assertEquals(LocalDate.of(2027,1,12),r.expectedArrival(),"Chegada com etapa extra");
 }
 private static void shouldAllowCustomStrategyWithoutChangingChain() {
  StageHandler head=new StageHandler(new ProcessStage("Producao","Fornecedor",10,20,30));
  head.linkWith(new StageHandler(new ProcessStage("Frete","Agente",5,10,15)));
  ScenarioStrategy average=stage->(stage.getOptimisticDays()+stage.getRealisticDays())/2;
  List<StageMilestone> milestones=new ArrayList<>();
  LocalDate arrival=head.handle(LocalDate.of(2026,12,1),average,milestones);
  assertEquals(LocalDate.of(2026,12,23),arrival,"Chegada com estrategia customizada");
  assertEquals(15,milestones.get(0).appliedDays(),"Etapa 1 com media");
  assertEquals(7,milestones.get(1).appliedDays(),"Etapa 2 com media");
 }
 private static void assertEquals(Object expected,Object actual,String message) {
  if(expected==null?actual!=null:!expected.equals(actual))throw new AssertionError(message+" | esperado: "+expected+", obtido: "+actual);
 }
}