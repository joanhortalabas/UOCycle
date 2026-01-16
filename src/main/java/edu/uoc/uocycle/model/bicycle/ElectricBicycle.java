package edu.uoc.uocycle.model.bicycle;
import java.time.LocalDate;

public class ElectricBicycle extends Bicycle {
    private Battery battery;
    private Motor motor;

    //Constructor
    public ElectricBicycle(String id, BicycleStatus bicycleStatus, float weight, LocalDate registrationDate,
                           LocalDate lastMaintenanceDate,  Battery battery, Motor motor) {
        super(id, bicycleStatus, weight, registrationDate, lastMaintenanceDate);
        setBattery(battery);
        setMotor(motor);
    }

    //Setters
    public void setBattery(Battery battery){
        this.battery = battery;
    }
    public void setMotor(Motor motor){
        this.motor = motor;
    }
    //Getters
    public Battery getBattery(){
        return this.battery;
    }
    public Motor getMotor(){
        return this.motor;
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
                + "\"type\":\"ELECTRIC\","
                + "\"battery\":" + getBattery().toString() + ","
                + "\"motor\":" + getMotor().toString()
                + "}";
    }
}
