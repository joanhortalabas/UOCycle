package edu.uoc.uocycle.model.bicycle;

import java.time.LocalDate;

public class MechanicalBicycle extends Bicycle {
    private int gearCount;
    private GearType gearType;
    private Boolean hasBasket;

    //Constructor
    public MechanicalBicycle(String id, BicycleStatus bicycleStatus, float weight, LocalDate registrationDate,
                   LocalDate lastMaintenanceDate, int gearCount, GearType gearType,  Boolean hasBasket) {
        super (id, bicycleStatus, weight, registrationDate, lastMaintenanceDate);
        setGearCount(gearCount);
        setGearType(gearType);
        setBasket(hasBasket);
    }

    //Setters

    public void setGearCount(int gearCount) throws BicycleException {
        if (gearCount <= 0) {
            throw new BicycleException(BicycleException.INVALID_GEAR_COUNT);
        } else {
            this.gearCount = gearCount;
        }
    }
    public void setGearType(GearType gearType) throws BicycleException {
        if (gearType == null) {
            throw new BicycleException(BicycleException.INVALID_GEAR_TYPE);
        } else {
        this.gearType = gearType;
        }
    }
    public void setBasket(Boolean hasBasket) throws BicycleException {
        this.hasBasket = hasBasket;
    }

    //Getters
    public int getGearCount() {
        return gearCount;
    }
    public GearType getGearType() {
        return gearType;
    }
    public Boolean hasBasket() {
        return hasBasket;
    }

    //JSON
    @Override
    public String toString() {
        return "{"
                + "\"id\":\"" + getId() + "\","
                + "\"status\":\"" + getBicycleStatus().toString() + "\","
                + "\"weight\":" + String.format(java.util.Locale.US, "%.1f", getWeight()) + ","
                + "\"registrationDate\":\"" + getRegistrationDate() + "\","
                + "\"lastMaintenanceDate\":\"" + getLastMaintenanceDate() + "\","
                + "\"type\":\"MECHANICAL\","
                + "\"mechanical\":{"
                + "\"gearCount\":" + getGearCount() + ","
                + "\"gearType\":\"" + getGearType().toString() + "\","
                + "\"hasBasket\":" + hasBasket()
                + "}"
                + "}";
    }
}
