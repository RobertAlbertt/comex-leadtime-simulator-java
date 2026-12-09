package com.comex.leadtime.chain;
import com.comex.leadtime.model.ProcessStage;
import com.comex.leadtime.model.StageMilestone;
import com.comex.leadtime.strategy.ScenarioStrategy;
import java.time.LocalDate;
import java.util.List;
public class StageHandler {
    private final ProcessStage stage;
    private StageHandler next;
    public StageHandler(ProcessStage stage) { this.stage = stage; }
    public StageHandler linkWith(StageHandler next) { this.next = next; return next; }
    public LocalDate handle(LocalDate currentDate, ScenarioStrategy strategy, List<StageMilestone> milestones) {
        int days = strategy.resolveDays(stage);
        LocalDate milestoneDate = currentDate.plusDays(days);
        milestones.add(new StageMilestone(stage.getName(), stage.getOwner(), days, milestoneDate));
        if (next != null) return next.handle(milestoneDate, strategy, milestones);
        return milestoneDate;
    }
}