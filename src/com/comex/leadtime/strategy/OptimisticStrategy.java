package com.comex.leadtime.strategy;
import com.comex.leadtime.model.ProcessStage;
public class OptimisticStrategy implements ScenarioStrategy {
    @Override public int resolveDays(ProcessStage stage){return stage.getOptimisticDays();}
}