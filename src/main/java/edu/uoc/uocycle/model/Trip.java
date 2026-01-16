package edu.uoc.uocycle.model;

import edu.uoc.uocycle.model.bicycle.Bicycle;
import edu.uoc.uocycle.model.bicycle.BicycleException;

import java.time.LocalDateTime;

public class Trip {
    private Bicycle bicycle;
    private Station startStation;
    private Station endStation;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double distance;

    //Constructor
    public Trip (Bicycle bicycle, Station startStation, LocalDateTime startTime){
        setBicycle(bicycle);
        setStartStation(startStation);
        setStartTime(startTime);
        this.endStation = null;
        this.endTime = null;
        this.distance = 0.0;
    }

    //Setters
    public void setBicycle(Bicycle bicycle) throws BicycleException{
        if (bicycle == null){
            throw new BicycleException(BicycleException.INVALID_BICYCLE);
        } else {
            this.bicycle = bicycle;
        }
    }
    public void setStartStation(Station startStation) throws TripException{
        if (startStation == null){
            throw new TripException(TripException.INVALID_START_STATION);
        } else {
            this.startStation = startStation;
        }
    }
    public void setEndStation(Station endStation) throws TripException{
        if (endStation == null){
            throw new TripException(TripException.INVALID_END_STATION);
        } else {
            this.endStation = endStation;
        }
    }
    public void setStartTime(LocalDateTime startTime){
        if (startTime == null || startTime.isAfter(LocalDateTime.now())){
            throw new TripException(TripException.INVALID_START_TIME);
        } else {
            this.startTime = startTime;
        }
    }
    public void setEndTime(LocalDateTime endTime){
        if (endTime == null || endTime.isAfter(LocalDateTime.now())){
            throw new TripException(TripException.INVALID_END_TIME);
        } else {
            this.endTime = endTime;
        }
    }
    public void setDistance(Station startStation, Station endStation) throws TripException{
        if (this.endStation == null){
            throw new TripException(TripException.TRIP_NOT_FINISHED);
        } else {
            double lat1 = startStation.getLatitude();
            double lon1 = startStation.getLongitude();
            double lat2 = endStation.getLatitude();
            double lon2 = endStation.getLongitude();

            this.distance = haversineFormula(lat1, lon1, lat2, lon2);
        }
    }

    //Getters
    public Bicycle getBicycle() {
        return this.bicycle;
    }
    public Station getStartStation() {
        return this.startStation;
    }
    public Station getEndStation() {
        return this.endStation;
    }
    public LocalDateTime getStartTime() {
        return this.startTime;
    }
    public LocalDateTime getEndTime() {
        return this.endTime;
    }
    public double getDistance() {
        return this.distance;
    }

    //Other Methods
    public double haversineFormula(double lat1, double lon1, double lat2, double lon2){
        final double R = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double rLat1 = Math.toRadians(lat1);
        double rLat2 = Math.toRadians(lat2);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(rLat1) * Math.cos(rLat2)
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    public Boolean isInProgress (){
        return (endTime == null || endStation == null);
    }
    public void finishTrip(Station endStation, LocalDateTime endTime) throws TripException{
        if (endStation == null) {
            throw new TripException(TripException.INVALID_END_STATION);
        } else if (endTime == null) {
            throw new TripException(TripException.INVALID_END_TIME);
        } else if (endTime.isBefore(startTime)){
            throw new TripException(TripException.END_IS_BEFORE_START);
        } else {
            setEndStation(endStation);
            setEndTime(endTime);
            setDistance(this.startStation, endStation);
        }
    }
}
