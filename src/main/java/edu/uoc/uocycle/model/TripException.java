package edu.uoc.uocycle.model;

public class TripException extends RuntimeException {
    public static final String INVALID_START_STATION = "[ERROR] Start station cannot be null.";
    public static final String INVALID_END_STATION = "[ERROR] End station cannot be null.";
    public static final String INVALID_START_TIME = "[ERROR] Start time cannot be null or in the future.";
    public static final String INVALID_END_TIME = "[ERROR] End time cannot be null or in the future.";
    public static final String TRIP_NOT_FINISHED = "[ERROR] The trip is not finished.";
    public static final String END_IS_BEFORE_START = "[ERROR] The trip cannot end if it has not started.";


    public TripException(String message) {
        super(message);
    }
}
