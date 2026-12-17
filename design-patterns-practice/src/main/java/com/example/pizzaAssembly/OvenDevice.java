package com.example.pizzaAssembly;

public class OvenDevice {
    private float temperatureCelsius = 0.0f;
    private float timeLeft = 0.0f;
    private OvenMode mode = OvenMode.NONE;

    public static enum OvenMode {
        NONE,
        GRILL,
        PIZZA,
        BAKE
    }

    public void turnOn() {
        System.out.println("Turning on oven");
    }

    public void turnOff() {
        System.out.println("Turning off oven");
    }

    public void setTimer(float timeMin) { timeLeft = timeMin; }
    public float getTimer() { return timeLeft; }

    public void setTemperatureC(float tempC) { this.temperatureCelsius = tempC; }
    public float getTemperature() { return temperatureCelsius; } 

    public void setMode(OvenMode mode) { this.mode = mode; }
    public OvenMode getMode() { return mode; }
}
