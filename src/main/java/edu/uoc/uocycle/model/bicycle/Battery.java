package edu.uoc.uocycle.model.bicycle;

public class Battery {
    private int capacity;
    private int voltage;
    private float current;

    //Constructor
    public Battery (int capacity, int voltage, float current){
        setCapacity (capacity);
        setVoltage (voltage);
        setCurrent (current);
    }

    //Setters
    public void setCapacity (int capacity) throws BicycleException{
        if (capacity <= 0){
            throw new BicycleException(BicycleException.INVALID_BATTERY);
        } else {
            this.capacity = capacity;
        }
    }
    public void setVoltage (int voltage) throws BicycleException{
        if (voltage <= 0){
            throw new BicycleException(BicycleException.INVALID_BATTERY);
        } else {
            this.voltage = voltage;
        }
    }
    public void setCurrent (float current) throws BicycleException{
        if (current <= 0){
            throw new BicycleException(BicycleException.INVALID_BATTERY);
        } else {
            this.current = current;
        }
    }

    //Getters
    public int getCapacity() {
        return this.capacity;
    }
    public int getVoltage() {
        return this.voltage;
    }
    public float getCurrent() {
        return this.current;
    }

    //JSON
    @Override
    public String toString() {
        return "{"
                + "\"capacityWh\":" + capacity + ","
                + "\"voltageV\":" + voltage + ","
                + "\"currentAh\":" + String.format(java.util.Locale.US, "%.1f", current)
                + "}";
    }
}
