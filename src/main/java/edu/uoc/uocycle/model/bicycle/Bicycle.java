package edu.uoc.uocycle.model.bicycle;

import com.google.gson.Gson;

import java.time.LocalDate;

public abstract class Bicycle {
    private String id;
    private BicycleStatus bicycleStatus;
    private float weight;
    private LocalDate registrationDate;
    private LocalDate lastMaintenanceDate;

    //Constructor
    protected Bicycle(String id, BicycleStatus bicycleStatus, float weight, LocalDate registrationDate, LocalDate lastMaintenanceDate) {
        setId (id);
        setBicycleStatus(bicycleStatus);
        setWeight (weight);
        setRegistrationDate(registrationDate);
        setLastMaintenanceDate(lastMaintenanceDate);
    }

    //Setters
    public void setId(String id) throws BicycleException {
        if (id == null || id.trim().isEmpty()) {
            throw new  BicycleException(BicycleException.INVALID_ID);
        } else {
            this.id = id;
        }
    }
    public void setBicycleStatus(BicycleStatus bicycleStatus) throws BicycleException {
        if (bicycleStatus == null) {
            throw new  BicycleException(BicycleException.INVALID_STATUS);
        } else {
            this.bicycleStatus = bicycleStatus;
        }
    }
    public void setWeight(float weight) throws BicycleException {
        if (weight <= 0){
            throw new  BicycleException(BicycleException.INVALID_WEIGHT);
        } else {
            this.weight = weight;
        }
    }
    public void setRegistrationDate(LocalDate registrationDate) throws BicycleException {
        if (registrationDate == null || registrationDate.isAfter(LocalDate.now())) {
            throw new  BicycleException(BicycleException.INVALID_REGISTRATION_DATE);
        } else {
            this.registrationDate = registrationDate;
        }
    }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) throws BicycleException {
        if (lastMaintenanceDate == null || lastMaintenanceDate.isAfter(LocalDate.now())) {
            throw new BicycleException(BicycleException.INVALID_LAST_MAINTENANCE_DATE);
        } else if (this.registrationDate != null && lastMaintenanceDate.isBefore(this.registrationDate)) {
            throw new BicycleException(BicycleException.INVALID_LAST_MAINTENANCE_DATE);
        } else {
            this.lastMaintenanceDate = lastMaintenanceDate;
        }
    }

    //Getters
    public String getId() {
        return this.id;
    }
    public BicycleStatus getBicycleStatus() {
        return this.bicycleStatus;
    }
    public float getWeight() {
        return this.weight;
    }
    public LocalDate getRegistrationDate() {
        return this.registrationDate;
    }
    public LocalDate getLastMaintenanceDate() {
        return this.lastMaintenanceDate;
    }

    //Other Methods
    public Boolean isAvailable(){
        if (this.bicycleStatus.equals(BicycleStatus.AVAILABLE)){
            return true;
        } else {
            return false;
        }
    }
    @Override
    public String toString() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }
}
