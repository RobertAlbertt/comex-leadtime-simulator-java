package com.comex.leadtime.model;
import java.time.LocalDate;
public record StageMilestone(String stageName, String owner, int appliedDays, LocalDate expectedDate) {}