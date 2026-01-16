package edu.uoc.uocycle.controller;

import edu.uoc.uocycle.model.Station;
import edu.uoc.uocycle.model.Trip;
import edu.uoc.uocycle.model.User;
import edu.uoc.uocycle.model.bicycle.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class UOCycleController {

    //TODO: declare the attributes here
    private String stationsFilePath;
    private String bicyclesFilePath;
    private String bicyclesStationOriginFilePath;
    private Map<String, Station> stations;
    private Map<String, Bicycle> bicycles;
    private User user;

    /**
     * Constructor
     * Initializes the attributes and loads the data from the files
     * @param stationsFilePath Path to the stations data file
     * @param bicyclesFilePath Path to the bicycles data file
     * @param bicyclesStationOriginFilePath Path to the bicycles-station origin data file
     * @throws Exception If an error occurs while loading the data
     */
    public UOCycleController(String stationsFilePath, String bicyclesFilePath, String bicyclesStationOriginFilePath) throws Exception {
        if (stationsFilePath == null || stationsFilePath.isEmpty()) {
            throw new Exception("Stations file path is null or empty.");
        }
        if (bicyclesFilePath == null || bicyclesFilePath.isEmpty()) {
            throw new Exception("Bicycles file path is null or empty.");
        }
        if (bicyclesStationOriginFilePath == null || bicyclesStationOriginFilePath.isEmpty()) {
            throw new Exception("Bicycles file path is null or empty.");
        }
        // Es considera millor passar els 3 if abans d'assignar els resultats, per evitar l'assignació d'alguna variable
        // fins i tot quan l'input no és correcte en la seva totalitat.
        this.stationsFilePath = stationsFilePath;
        this.bicyclesFilePath = bicyclesFilePath;
        this.bicyclesStationOriginFilePath = bicyclesStationOriginFilePath;
        this.stations = new LinkedHashMap<>();
        this.bicycles = new HashMap<>();
        this.user=null;

        loadStations(stationsFilePath);
        loadBicycles(bicyclesFilePath, bicyclesStationOriginFilePath);
    }

    /**
     * Reads a table from a file
     * @param filename Name of the file to read
     * @param expectedParts Expected number of parts per line (0 for any)
     * @return List of string arrays, each array representing a line split by '|'
     */
    private List<String[]> readTable(String filename, int expectedParts) {
        List<String[]> rows = new ArrayList<>();
        String path = "/data/" + filename;

        try (InputStream is = getClass().getResourceAsStream(path)) {
            if (is == null) {
                System.err.println("File not found: " + path);
                return rows;
            }
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                int lineNo = 0;
                while ((line = br.readLine()) != null) {
                    lineNo++;
                    String raw = line;
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;

                    String[] parts = line.split("\\|", -1);
                    if (expectedParts > 0 && parts.length != expectedParts) {
                        System.err.printf("Invalid line format (%s:%d): %s%n", filename, lineNo, raw);
                        continue;
                    }
                    for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();
                    rows.add(parts);
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading file " + path + ": " + e.getMessage());
        }
        return rows;
    }

    /**
     * Loads stations from file
     * @param filename Name of the file containing station data
     * @throws Exception If an error occurs while loading stations
     */
    private void loadStations(String filename) throws Exception {
        // id|lat|lon|address|maxCapacity
        for (String[] parts : readTable(filename, 5)) {
            String id = parts[0];
            double latitude = Double.parseDouble(parts[1]);
            double longitude = Double.parseDouble(parts[2]);
            String address = parts[3];
            int maxCapacity = Integer.parseInt(parts[4]);
            addStation(id, latitude, longitude, address, maxCapacity);
        }
    }

    /**
     * Loads bicycles from files
     * @param bicyclesFilePath Path to the bicycles data file
     * @param bicyclesStationOriginFilePath Path to the bicycles-station origin data file
     * @throws Exception If an error occurs while loading bicycles
     */
    private void loadBicycles(String bicyclesFilePath, String bicyclesStationOriginFilePath) throws Exception {
        // type|args
        for (String[] parts : readTable(bicyclesFilePath, 2)) {
            addBicycle(parts[0], parts[1]);
        }
        // bicycleId|stationId
        for (String[] parts : readTable(bicyclesStationOriginFilePath, 2)) {
            addBicycleToStation(parts[0], parts[1]);
        }
    }

    /**
     * Adds a station to the list
     * @param id Station ID
     * @param latitude Station location latitude
     * @param longitude Station location longitude
     * @param address Station location address
     * @param maxCapacity Station maximum capacity
     * @throws Exception If an error occurs while creating the station or adding it to the list
     */
    public void addStation(String id, double latitude, double longitude, String address, int maxCapacity) throws Exception {
        Station station = new Station(id, latitude, longitude, address, maxCapacity);
        stations.put(id, station);
    }

    /**
     * Adds a bicycle to the hashtable
     * @param type Type of bicycle (MECHANICAL or ELECTRICAL)
     * @param args Arguments for the bicycle constructor
     * @throws Exception If an error occurs while creating the bicycle or adding it to the hashtable
     */
    public void addBicycle(String type, String args) throws Exception {
        String[] parts;
        if (Objects.equals(type, "MECHANICAL")) {
            parts = readArgsBicycle(args, 8);
            String id = parts[0];
            BicycleStatus status = BicycleStatus.valueOf(parts[1]);
            float weight = Float.parseFloat(parts[2]);
            LocalDate registrationDate = LocalDate.parse(parts[3], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate lastMaintenanceDate = LocalDate.parse(parts[4], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            int gearCount = Integer.parseInt(parts[5]);
            GearType gearType = GearType.valueOf(parts[6]);
            Boolean hasBasket = Boolean.parseBoolean(parts[7]);
            addMechanicalBicycleToList(id, status, weight, registrationDate,
                    lastMaintenanceDate, gearCount, gearType, hasBasket);
        } else if (Objects.equals(type, "ELECTRICAL")) {
            parts = readArgsBicycle(args, 11);
            String id = parts[0];
            BicycleStatus status = BicycleStatus.valueOf(parts[1]);
            float weight = Float.parseFloat(parts[2]);
            LocalDate registrationDate = LocalDate.parse(parts[3], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate lastMaintenanceDate = LocalDate.parse(parts[4], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            int capacity = Integer.parseInt(parts[5]);
            int voltage = Integer.parseInt(parts[6]);
            float current = Float.parseFloat(parts[7]);
            Battery battery = new Battery(capacity, voltage, current);
            int power = Integer.parseInt(parts[8]);
            float maxSpeed = Float.parseFloat(parts[9]);
            Boolean hasRegenerativeBreaking = Boolean.parseBoolean(parts[10]);
            Motor motor = new Motor(power, maxSpeed, hasRegenerativeBreaking);
            addElectricalBicycleToList(id, status, weight, registrationDate, lastMaintenanceDate, battery, motor);
        } else {
            throw new Exception ("Invalid Bicycle type");
        }
    }

    public String[] readArgsBicycle (String args, int bicycleExpectedParts) throws Exception {
        String[] parts = args.split(",", -1);
        if (bicycleExpectedParts > 0 && parts.length != bicycleExpectedParts) {
            throw new Exception("Invalid bicycle format.");
            
        }
        for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();
        return parts;
    }

    public void addMechanicalBicycleToList(String id, BicycleStatus status, float weight, LocalDate registrationDate,
                               LocalDate lastMaintenanceDate, int gearCount, GearType gearType, Boolean hasBasket){
        MechanicalBicycle mechanicalBicycle = new MechanicalBicycle(id, status, weight, registrationDate, lastMaintenanceDate, gearCount, gearType, hasBasket);
        bicycles.put(id, mechanicalBicycle);
    }
    public void addElectricalBicycleToList(String id, BicycleStatus bicycleStatus, float weight, LocalDate registrationDate,
                           LocalDate lastMaintenanceDate,  Battery battery, Motor motor) {
        ElectricBicycle electricBicycle = new ElectricBicycle(id, bicycleStatus, weight, registrationDate, lastMaintenanceDate, battery, motor);
        bicycles.put(id, electricBicycle);
    }
    /**
     * Adds a bicycle to a station
     * @param bicycleId ID of the bicycle to add
     * @param stationId ID of the station to which the bicycle will be added
     * @throws Exception If the bicycle or station is not found, or if an error occurs while adding the bicycle to the station
     */
    public void addBicycleToStation(String bicycleId, String stationId) throws Exception {
        Station station = stations.get(stationId);
        if (station == null || !stations.containsKey(stationId)) {
            throw new Exception("Station not found.");
        }
        Bicycle bicycle = bicycles.get(bicycleId);
        if (bicycle == null || !bicycles.containsKey(bicycleId)) {
            throw new Exception("Bicycle not found.");
        }
        station.addBicycle(bicycle);
    }

    /**
     * Returns the list of stations as an array
     * @return Array of stations
     */
    public Object[] getStations() {
        return stations.values().toArray();
    }

    /**
     * Returns the list of bicycles as an array
     * @return Array of bicycles
     */
    public Object[] getBicycles() {
        return bicycles.values().toArray();
    }

    /**
     * Returns the bicycles of a station as an array
     * @return Array of bicycles in the specified station
     * @throws Exception If the station is not found
     */
    public Object[] getBicyclesByStation(String stationId) throws Exception {
        Station station = stations.get(stationId);
        if (station == null || !stations.containsKey(stationId)) {
            throw new Exception("Station not found.");
        }
        return station.getBicycles();
    }

    /**
     * Creates a new user
     * @param userName Name of the user
     * @throws Exception If an error occurs while creating the user
     */
    public void createUser(String userName) throws Exception {
        if (userName == null || userName.trim().isEmpty()){
            throw new Exception ("User name cannot be null or empty");
        }else {
            this.user = new User(userName);
        }
            
    }

    /**
     * Returns the current username
     * @return Current username
     */
    public String getUserName() {
        if (user == null) {
            return null;
        }
        return user.getName();
    }

    /**
     * Starts a trip by selecting the start station and bicycle
     * @param stationId The ID of the start station
     * @param bicycleId The ID of the selected bicycle
     * @throws Exception If the station or user is not found, or if an error occurs while starting the trip
     */
    public void startTrip(String stationId, String bicycleId) throws Exception {
        if (user == null) {
            throw new Exception ("User is not registered yet.");
        }
        if (user.hasTripInProgress()){
            throw new Exception ("There is already a trip in progress.");
        }
        if (stationId == null || stationId.trim().isEmpty()){
            throw new Exception ("Station ID cannot be null or empty.");
        }
        Station station = stations.get(stationId);
        if (station == null || !stations.containsKey(stationId)) {
            throw new Exception("Station not found.");
        }
        if (bicycleId == null || bicycleId.trim().isEmpty()){
            throw new Exception ("Bicycle ID cannot be null or empty.");
        }
        Bicycle bicycle = bicycles.get(bicycleId);
        if (bicycle == null || !bicycles.containsKey(bicycleId)) {
            throw new Exception("Bicycle not found.");
        }
        if (bicycle.getBicycleStatus() != BicycleStatus.AVAILABLE){
            throw new Exception ("Bicycle status has to be AVAILABLE.");
        }
        if (station.getBicycle(bicycleId) == null){
            throw new Exception("Bicycle " + bicycleId + " is not in station " + stationId + ".");
        } else {
            station.removeBicycle(bicycleId);
            user.startTrip(bicycle, station, LocalDateTime.now());
        }
    }

    /**
     * Ends the current trip by selecting the end station
     * @param stationId The ID of the end station
     * @return A JSON string with the trip summary
     * @throws Exception If the station or user is not found, or if an error occurs while ending the trip
     */
    public String endTrip(String stationId) throws Exception {
        if (user == null) {
            throw new Exception("User is not registered yet.");
        }
        if (!user.hasTripInProgress()) {
            throw new Exception("[ERROR] The trip is already finished.");
        }
        if (stationId == null || stationId.trim().isEmpty()) {
            throw new Exception("Invalid stationId");
        }
        Station destination = stations.get(stationId);
        if (destination == null) {
            throw new Exception("Station not found: " + stationId);
        }
        if (!destination.hasFreeSpace()) {
            throw new Exception("Destination station is full");
        } else {
            Trip currentTrip = user.getCurrentTrip();
            currentTrip.finishTrip(destination, LocalDateTime.now());
            Bicycle bicycle = currentTrip.getBicycle();
            destination.addBicycle(bicycle);
            user.endTrip(destination, currentTrip.getEndTime());
            return tripFinishedToJson(currentTrip);
        }
    }

    /**
     * Checks if a trip has been started
     * @return True if a trip has been started, otherwise false
     */
    public boolean isTripStarted() {
        return user != null && user.hasTripInProgress();
    }

    /**
     * Returns the current trip of the user as a JSON string
     * @return Current trip in JSON format
     */
    public String getCurrentTrip() {
        if (user == null || !user.hasTripInProgress()) {
            return null;
        } else {
            Trip currentTrip = user.getCurrentTrip();
            return "{"
                    + "\"bicycle\":" + currentTrip.getBicycle().toString() + ","
                    + "\"startStation\":" + currentTrip.getStartStation().toString() + ","
                    + "\"startTime\":\"" + currentTrip.getStartTime() + "\","
                    + "\"distance\":0.0"
                    + "}";
        }
    }

    /**
     * Returns the trips of the current user as an array of strings
     * @return Array of trips in JSON format
     */
    public String[] getTrips() {
        List<String> result = new ArrayList<>();
        for (Trip t : user.getTrips()) {
            result.add(tripFinishedToJson(t));
        }
        if (user.hasTripInProgress()) {
            Trip current = user.getCurrentTrip();
            result.add(tripInProgressToJson(current));
        }
        return result.toArray(new String[0]);
    }

    private String tripFinishedToJson(Trip t) {
        return "{"
                + "\"bicycle\":" + t.getBicycle().toString() + ","
                + "\"startStation\":" + t.getStartStation().toString() + ","
                + "\"startTime\":\"" + t.getStartTime().toString() + "\","
                + "\"endStation\":" + t.getEndStation().toString() + ","
                + "\"endTime\":\"" + t.getEndTime().toString() + "\","
                + "\"distance\":" + String.format(java.util.Locale.US, "%.2f", t.getDistance())
                + "}";
    }
    private String tripInProgressToJson(Trip t) {
        return "{"
                + "\"bicycle\":" + t.getBicycle().toString() + ","
                + "\"startStation\":" + t.getStartStation().toString() + ","
                + "\"startTime\":\"" + t.getStartTime().toString() + "\","
                + "\"distance\":0.00"
                + "}";
    }

}
