package edu.uoc.uocycle.model;
import java.util.HashMap;
import java.util.LinkedHashMap;

import com.google.gson.Gson;
import edu.uoc.uocycle.model.bicycle.Bicycle;
import edu.uoc.uocycle.model.bicycle.BicycleException;

public class Station {
    private String id;
    private double latitude;
    private double longitude;
    private String address;
    private int maxCapacity;
    private LinkedHashMap<String, Bicycle> stationBicycles;

    //Constructor
    public Station(String id, double latitude, double longitude, String address, int maxCapacity) {
        setId(id);
        setLatitude(latitude);
        setLongitude(longitude);
        setAddress(address);
        setMaxCapacity(maxCapacity);
        this.stationBicycles = new LinkedHashMap<>();
    }

    //Setters
    public void setId(String id) throws StationException{
        if (id == null || id.trim().isEmpty()) {
            throw new StationException(StationException.INVALID_STATION_ID);
        } else {
            this.id = id;
        }
    }
    public void setLatitude(double latitude) throws StationException {
        if (latitude <= -90.0 || latitude >= 90.0) {
            throw new StationException(StationException.INVALID_LATITUDE);
        } else {
            this.latitude = latitude;
        }
    }
    public void setLongitude(double longitude) throws StationException {
        if (longitude <= -180.0 || longitude >= 180.0) {
            throw new StationException(StationException.INVALID_LONGITUDE);
        } else {
            this.longitude = longitude;
        }
    }
    public void setAddress(String address) throws StationException {
        if (address == null || address.trim().isEmpty()) {
            throw new StationException(StationException.INVALID_ADDRESS);
        } else {
            this.address = address;
        }
    }
    public void setMaxCapacity(int maxCapacity) throws StationException {
        if (maxCapacity <= 0) {
            throw new StationException(StationException.INVALID_MAX_CAPACITY);
        } else {
            this.maxCapacity = maxCapacity;
        }
    }

    //Getters
    public String getId(Bicycle bicycle) {
        return this.id;
    }
    public double getLatitude() {
        return this.latitude;
    }
    public double getLongitude() {
        return this.longitude;
    }
    public String getAddress() {
        return this.address;
    }
    public int getMaxCapacity() {
        return this.maxCapacity;
    }
    public Bicycle getBicycle(String bicycleId) throws BicycleException {
        if (id == null || bicycleId.trim().isEmpty()) {
            throw new BicycleException(BicycleException.INVALID_ID);
        } else {
            Bicycle bicycle = stationBicycles.get(bicycleId);
            if (bicycle == null) {
                throw new  BicycleException(BicycleException.BICYCLE_NOT_FOUND);
            } else  {
                return bicycle;
            }
        }
    }
    // Es crea aquesta funció per facilitar les funcions del Controller
    public Object[] getBicycles() {
        return stationBicycles.values().toArray();
    }
    public boolean containsBicycle(String bicycleId) {
        return stationBicycles.containsKey(bicycleId);
    }

    //Other methods
    public void addBicycle (Bicycle bicycle) throws StationException, BicycleException {
        if (bicycle == null) {
            throw new BicycleException(BicycleException.INVALID_BICYCLE);
        } else if (stationBicycles.containsKey(bicycle.getId())) {
            throw new StationException(StationException.INVALID_BICYCLE_ALREADY_STATION);
        } else if (!hasFreeSpace()) {
            throw new StationException(StationException.INVALID_STATION_FULL);
        } else {
            stationBicycles.put(bicycle.getId(), bicycle);
        }
    }
    public void removeBicycle (String bicycleId) throws BicycleException {
        if (bicycleId == null || bicycleId.trim().isEmpty()) {
            throw new BicycleException(BicycleException.INVALID_BICYCLE);
        } else {
            stationBicycles.remove(bicycleId);
        }
    }
    public Boolean hasFreeSpace(){
        return (stationBicycles.size() < maxCapacity);
    }
    @Override
    public String toString() {
        return "{"
                + "\"id\":\"" + id + "\","
                + "\"location\":{"
                + "\"latitude\":" + Double.toString(latitude) + ","
                + "\"longitude\":" + Double.toString(longitude) + ","
                + "\"address\":\"" + address + "\""
                + "},"
                + "\"MAX_CAPACITY\":" + maxCapacity
                + "}";
    }


}
