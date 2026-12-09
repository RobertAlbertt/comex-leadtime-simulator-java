package com.comex.leadtime.model;
public enum Scenario {
    OPTIMISTIC("Otimista"), REALISTIC("Realista"), PESSIMISTIC("Pessimista");
    private final String label;
    Scenario(String label){this.label=label;}
    public String getLabel(){return label;}
}