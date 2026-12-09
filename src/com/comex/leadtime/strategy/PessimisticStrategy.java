package com.comex.leadtime.strategy;
import com.comex.leadtime.model.ProcessStage;
public class PessimisticStrategy implements ScenarioStrategy {
    @Override public int resolveDays(ProcessStage stage){return stage.getPessimisticDays();}
}