package com.comex.leadtime.model;
public enum TransportModal {
    MARITIME("Maritimo (FCL / LCL)"), AIR("Aereo"), COURIER("Courrier"), ROAD("Rodoviario");
    private final String label;
    TransportModal(String label){this.label=label;}
    public String getLabel(){return label;}
}