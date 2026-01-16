package edu.uoc.uocycle.model;

import edu.uoc.uocycle.model.bicycle.Bicycle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Trip> trips;
    private Trip currentTrip;

    //Constructor
    public User (String name){
        setName(name);
        this.trips = new ArrayList<>();
        this.currentTrip=null;
    }

    //Setters
    public void setName(String name) throws UserException{
        if (name == null || name.trim().isEmpty()){
            throw new UserException(UserException.INVALID_USER_NAME);
        } else {
            this.name = name;
        }
    }
    //Getters
    public String getName(){
        return this.name;
    }
    public List<Trip> getTrips() {
        return trips;
    }
    public Trip getCurrentTrip() {
        return currentTrip;
    }

    //Other Methods
    public void startTrip(Bicycle bicycle, Station startStation, LocalDateTime startTime) throws UserException{
        if (hasTripInProgress()){
            throw new UserException(UserException.TRIP_ALREADY_STARTED);
        } else {
            this.currentTrip= new Trip(bicycle, startStation, startTime);
        }
    }
    public void endTrip(Station endStation, LocalDateTime endTime) throws UserException{
        if (! hasTripInProgress()){
            throw new UserException(UserException.NO_CURRENT_TRIP);
        } else {
            currentTrip.finishTrip(endStation, endTime);
            trips.add(currentTrip);
            currentTrip=null;
        }
    }
    public Boolean hasTripInProgress(){
        return (currentTrip!=null);
    }
}
