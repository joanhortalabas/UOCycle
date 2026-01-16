package edu.uoc.uocycle.model.bicycle;

public class BicycleException extends RuntimeException {
    public static final String BICYCLE_NOT_FOUND = "[ERROR] This bicycle is not in this station.";
    public static final String INVALID_BICYCLE = "[ERROR] Bicycle cannot be null.";
    public static final String INVALID_ID = "[ERROR] Bicycle id cannot be null or empty.";
    public static final String INVALID_STATUS = "[ERROR] Bicycle status cannot be null.";
    public static final String INVALID_WEIGHT = "[ERROR] Weight cannot be 0 or negative.";
    public static final String INVALID_REGISTRATION_DATE = "[ERROR] Registration Date cannot be null or in the future.";
    public static final String INVALID_LAST_MAINTENANCE_DATE = "[ERROR] Last Maintenance Date cannot be null or in the future.";
    public static final String INVALID_GEAR_COUNT = "[ERROR] Gear count cannot be 0 or negative.";
    public static final String INVALID_GEAR_TYPE = "[ERROR] Gear type cannot be null.";
    public static final String INVALID_BATTERY = "[ERROR] At least one of the battery inputs is incorrect.";
    public static final String INVALID_MOTOR = "[ERROR] At least one of the motor inputs is incorrect.";


    public BicycleException(String message) {
        super(message);
    }
}
