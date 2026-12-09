package com.comex.leadtime.singleton;
import com.comex.leadtime.model.ProcessStage;
import com.comex.leadtime.model.TransportModal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
public final class ModalPresetRegistry {
 private final Map<TransportModal,List<ProcessStage>> presets;
 private ModalPresetRegistry() {
  presets=new EnumMap<>(TransportModal.class);
  presets.put(TransportModal.MARITIME,List.of(
   new ProcessStage("Emissao do Pedido (PO)","Compras",0,0,0),
   new ProcessStage("Pagamento / Fechamento Cambio","Financeiro / Compras",2,3,5),
   new ProcessStage("Producao e Prontidao da Carga","Fornecedor",135,150,175),
   new ProcessStage("Coleta e Embarque na Origem","Agente de Carga",0,0,5),
   new ProcessStage("Frete Internacional (Maritimo)","Armador / Agente",45,50,65),
   new ProcessStage("Desembaraco Aduaneiro (Receita)","Despachante",10,15,25),
   new ProcessStage("Transporte Rodoviario Nacional (Entrega)","Transportadora",0,0,3)));
  presets.put(TransportModal.AIR,List.of(
   new ProcessStage("Emissao do Pedido (PO)","Compras",0,0,0),
   new ProcessStage("Pagamento / Fechamento Cambio","Financeiro / Compras",1,2,3),
   new ProcessStage("Producao e Prontidao da Carga","Fornecedor",25,30,40),
   new ProcessStage("Coleta e Embarque na Origem","Agente de Carga",1,2,4),
   new ProcessStage("Frete Internacional (Aereo)","Cia Aerea / Agente",5,7,12),
   new ProcessStage("Desembaraco Aduaneiro (Receita)","Despachante",3,5,10),
   new ProcessStage("Transporte Rodoviario Nacional (Entrega)","Transportadora",1,2,4)));
  presets.put(TransportModal.COURIER,List.of(
   new ProcessStage("Emissao do Pedido (PO)","Compras",0,0,0),
   new ProcessStage("Pagamento / Fechamento Cambio","Financeiro / Compras",1,2,3),
   new ProcessStage("Producao e Prontidao da Carga","Fornecedor",10,15,20),
   new ProcessStage("Coleta na Origem","Courrier",0,1,2),
   new ProcessStage("Frete Internacional (Courrier)","Courrier",3,4,7),
   new ProcessStage("Desembaraco Formal","Courrier / Despachante",1,2,5),
   new ProcessStage("Entrega Final","Courrier",0,1,2)));
  presets.put(TransportModal.ROAD,List.of(
   new ProcessStage("Emissao do Pedido (PO)","Compras",0,0,0),
   new ProcessStage("Pagamento / Fechamento Cambio","Financeiro / Compras",1,2,3),
   new ProcessStage("Producao e Prontidao da Carga","Fornecedor",20,30,45),
   new ProcessStage("Coleta na Origem","Transportadora",1,1,3),
   new ProcessStage("Frete Internacional (Rodoviario)","Transportadora",5,8,14),
   new ProcessStage("Desembaraco Aduaneiro (Fronteira)","Despachante",2,3,7),
   new ProcessStage("Entrega na Fabrica","Transportadora",0,0,2)));
 }
 private static final class Holder { private static final ModalPresetRegistry INSTANCE=new ModalPresetRegistry(); }
 public static ModalPresetRegistry getInstance(){return Holder.INSTANCE;}
 public List<ProcessStage> getDefaultStages(TransportModal modal){return List.copyOf(presets.get(modal));}
}