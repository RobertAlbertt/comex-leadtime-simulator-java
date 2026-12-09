package com.comex.leadtime;
import com.comex.leadtime.facade.LeadTimeSimulatorFacade;
import com.comex.leadtime.model.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
public class Main {
 private static final DateTimeFormatter BR=DateTimeFormatter.ofPattern("dd/MM/yyyy");
 public static void main(String[] args) {
  LeadTimeSimulatorFacade simulator=new LeadTimeSimulatorFacade();
  String ref="TRANSFORMERBOARD H4 6.00 e 8.00 mm", supplier="Huisheng";
  LocalDate orderDate=LocalDate.of(2026,12,7), targetDate=LocalDate.of(2027,8,1);
  SimulationResult realistic=simulator.simulate(ref,supplier,TransportModal.MARITIME,orderDate,targetDate,Scenario.REALISTIC);
  printReport(realistic);
  System.out.println("\n--- Comparativo de Cenarios ---");
  Map<Scenario,SimulationResult> comparison=simulator.compareScenarios(ref,supplier,TransportModal.MARITIME,orderDate,targetDate);
  for(SimulationResult res:comparison.values()) {
   System.out.printf("%-11s | %3d dias | %4.1f meses | Chegada: %s | %s | Limite PO: %s%n",
    res.scenario().getLabel(),res.totalDays(),res.months(),res.expectedArrival().format(BR),
    formatSlack(res.slackDays()),res.latestOrderDate().format(BR));
  }
 }
 private static void printReport(SimulationResult res) {
  System.out.printf("Referencia: %s (%s)%n",res.reference(),res.supplier());
  System.out.printf("Emissao PO: %s | Prazo Alvo: %s | Cenario: %s%n%n",
   res.orderDate().format(BR),res.targetDate().format(BR),res.scenario().getLabel());
  System.out.printf("%-3s %-42s %-21s %4s  %s%n","#","Etapa","Responsavel","Dias","Marco");
  int idx=1;
  for(StageMilestone m:res.milestones()) System.out.printf("%-3d %-42s %-21s %4d  %s%n",
   idx++,m.stageName(),m.owner(),m.appliedDays(),m.expectedDate().format(BR));
  System.out.printf("%nLead Time Total: %d dias (%.1f meses)%n",res.totalDays(),res.months());
  System.out.printf("Previsao de Chegada: %s (%s)%n",res.expectedArrival().format(BR),formatSlack(res.slackDays()));
  System.out.printf("Data Limite p/ Emitir PO: %s%n",res.latestOrderDate().format(BR));
 }
 private static String formatSlack(Long d) {
  if(d==null)return "sem prazo alvo"; if(d>0)return "+"+d+" dias de folga";
  if(d==0)return "no limite (0 dias)"; return d+" dias de atraso";
 }
}