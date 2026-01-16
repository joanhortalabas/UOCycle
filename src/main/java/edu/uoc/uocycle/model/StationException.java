package edu.uoc.uocycle.model;

public class StationException extends RuntimeException {

    public static final String INVALID_STATION_ID = "[ERROR] ID cannot be null or empty.";
    public static final String INVALID_MAX_CAPACITY = "[ERROR] Max Capacity cannot be 0 or negative.";
    public static final String INVALID_LATITUDE = "[ERROR] Latitude cannot be smaller than -90.0 or bigger than 90.0.";
    public static final String INVALID_LONGITUDE = "[ERROR] Longitude cannot be smaller than -180.0 or bigger than 180.0.";
    public static final String INVALID_ADDRESS = "[ERROR] Address cannot be null or empty.";
    public static final String INVALID_STATION_FULL = "[ERROR] The station is already full.";
    public static final String INVALID_BICYCLE_ALREADY_STATION = "[ERROR] This bicycle is already in this station.";

    public StationException(String message) {
        super(message);
    }
}
