package com.comex.leadtime.model;
import java.time.LocalDate;
import java.util.List;
public record SimulationResult(String reference, String supplier, Scenario scenario, LocalDate orderDate,
 LocalDate targetDate, int totalDays, double months, LocalDate expectedArrival, Long slackDays,
 LocalDate latestOrderDate, List<StageMilestone> milestones) {}