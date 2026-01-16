package edu.uoc.uocycle.model.bicycle;

public enum BicycleStatus {
    AVAILABLE ("Available"),
    MAINTENANCE ("Maintenance"),
    LOST ("Lost"),
    RESERVED ("Reserved");

    private final String label;

    BicycleStatus(String label){
        this.label=label;
    }
    @Override
    public String toString() {
        return label;
    }

}
