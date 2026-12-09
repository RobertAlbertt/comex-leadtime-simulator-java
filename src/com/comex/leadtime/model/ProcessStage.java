package com.comex.leadtime.model;
public class ProcessStage {
    private final String name, owner;
    private final int optimisticDays, realisticDays, pessimisticDays;
    public ProcessStage(String name, String owner, int optimisticDays, int realisticDays, int pessimisticDays) {
        this.name=name; this.owner=owner;
        this.optimisticDays=Math.max(0,optimisticDays);
        this.realisticDays=Math.max(0,realisticDays);
        this.pessimisticDays=Math.max(0,pessimisticDays);
    }
    public String getName(){return name;}
    public String getOwner(){return owner;}
    public int getOptimisticDays(){return optimisticDays;}
    public int getRealisticDays(){return realisticDays;}
    public int getPessimisticDays(){return pessimisticDays;}
}