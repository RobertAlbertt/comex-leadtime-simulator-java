package com.comex.leadtime.strategy;
import com.comex.leadtime.model.ProcessStage;
public class RealisticStrategy implements ScenarioStrategy {
    @Override public int resolveDays(ProcessStage stage){return stage.getRealisticDays();}
}