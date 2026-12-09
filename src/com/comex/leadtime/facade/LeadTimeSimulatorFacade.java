package com.comex.leadtime.facade;
import com.comex.leadtime.chain.StageHandler;
import com.comex.leadtime.model.*;
import com.comex.leadtime.singleton.ModalPresetRegistry;
import com.comex.leadtime.strategy.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
public class LeadTimeSimulatorFacade {
 private final Map<Scenario,ScenarioStrategy> strategies;
 private final ModalPresetRegistry presetRegistry;
 public LeadTimeSimulatorFacade() {
  presetRegistry=ModalPresetRegistry.getInstance(); strategies=new EnumMap<>(Scenario.class);
  strategies.put(Scenario.OPTIMISTIC,new OptimisticStrategy());
  strategies.put(Scenario.REALISTIC,new RealisticStrategy());
  strategies.put(Scenario.PESSIMISTIC,new PessimisticStrategy());
 }
 public SimulationResult simulate(String reference,String supplier,TransportModal modal,LocalDate orderDate,LocalDate targetDate,Scenario scenario) {
  return simulateCustom(reference,supplier,presetRegistry.getDefaultStages(modal),orderDate,targetDate,scenario);
 }
 public SimulationResult simulateCustom(String reference,String supplier,List<ProcessStage> stages,LocalDate orderDate,LocalDate targetDate,Scenario scenario) {
  if(stages==null||stages.isEmpty())throw new IllegalArgumentException("Ao menos uma etapa e obrigatoria para a simulacao.");
  ScenarioStrategy strategy=strategies.get(scenario); StageHandler head=buildChain(stages);
  List<StageMilestone> milestones=new ArrayList<>(); LocalDate arrivalDate=head.handle(orderDate,strategy,milestones);
  int totalDays=milestones.stream().mapToInt(StageMilestone::appliedDays).sum();
  double months=Math.round((totalDays/30.0)*10.0)/10.0;
  Long slackDays=targetDate!=null?ChronoUnit.DAYS.between(arrivalDate,targetDate):null;
  LocalDate latestOrderDate=targetDate!=null?targetDate.minusDays(totalDays):null;
  return new SimulationResult(reference,supplier,scenario,orderDate,targetDate,totalDays,months,arrivalDate,slackDays,latestOrderDate,List.copyOf(milestones));
 }
 public Map<Scenario,SimulationResult> compareScenarios(String reference,String supplier,TransportModal modal,LocalDate orderDate,LocalDate targetDate) {
  Map<Scenario,SimulationResult> comparison=new EnumMap<>(Scenario.class);
  for(Scenario scenario:Scenario.values())comparison.put(scenario,simulate(reference,supplier,modal,orderDate,targetDate,scenario));
  return comparison;
 }
 private StageHandler buildChain(List<ProcessStage> stages) {
  StageHandler head=new StageHandler(stages.get(0)), current=head;
  for(int i=1;i<stages.size();i++)current=current.linkWith(new StageHandler(stages.get(i)));
  return head;
 }
}