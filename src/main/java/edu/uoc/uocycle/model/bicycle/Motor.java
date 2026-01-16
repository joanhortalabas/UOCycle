package edu.uoc.uocycle.model.bicycle;

public class Motor {
    private int power;
    private float maxSpeed;
    private Boolean hasRegenerativeBreaking;

    //Constructor
    public Motor (int power, float maxSpeed, Boolean hasRegenerativeBreaking) {
        setPower(power);
        setMaxSpeed(maxSpeed);
        setHasRegenerativeBreaking(hasRegenerativeBreaking);
    }

    //Setters
    public void setPower (int power) throws BicycleException {
        if (power <= 0){
            throw new BicycleException(BicycleException.INVALID_MOTOR);
        }else{
            this.power = power;
        }
    }
    public void setMaxSpeed (float maxSpeed) throws BicycleException {
        if (maxSpeed <= 0){
            throw new BicycleException(BicycleException.INVALID_MOTOR);
        } else {
            this.maxSpeed = maxSpeed;
        }
    }
    public void setHasRegenerativeBreaking(Boolean hasRegenerativeBreaking) throws BicycleException {
        if (hasRegenerativeBreaking == null){
            throw new BicycleException(BicycleException.INVALID_MOTOR);
        } else{
            this.hasRegenerativeBreaking = hasRegenerativeBreaking;
        }
    }

    //Getters
    public int getPower() {
        return this.power;
    }
    public float getMaxSpeed() {
        return this.maxSpeed;
    }
    public Boolean getHasRegenerativeBreaking() {
        return this.hasRegenerativeBreaking;
    }

    //JSON
    @Override
    public String toString() {
        return "{"
                + "\"power\":" + power + ","
                + "\"maxSpeed\":" + String.format(java.util.Locale.US, "%.1f", maxSpeed) + ","
                + "\"hasRegenerativeBraking\":" + hasRegenerativeBreaking
                + "}";
    }
}
