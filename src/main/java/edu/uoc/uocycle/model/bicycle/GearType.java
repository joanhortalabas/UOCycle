package edu.uoc.uocycle.model.bicycle;

public enum GearType {
    FIXED_GEAR ("Fixed Gear"),
    HUB ("Hub"),
    SINGLE_SPEED ("Single Speed"),
    DERAILLEUR ("Derailleur");

    private final String label;

    GearType(String label){
        this.label=label;
    }

    @Override
    public String toString() {
        return label;
    }
}
