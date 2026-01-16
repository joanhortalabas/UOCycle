package edu.uoc.uocycle.model;

public class UserException extends RuntimeException {
    public static final String INVALID_USER_NAME = "[ERROR] The user name cannot be null or empty.";
    public static final String TRIP_ALREADY_STARTED = "[ERROR] Finish your last trip before you start a new one.";
    public static final String NO_CURRENT_TRIP = "[ERROR] There is no trip in progress.";

    public UserException(String message) {
        super(message);
    }
}
