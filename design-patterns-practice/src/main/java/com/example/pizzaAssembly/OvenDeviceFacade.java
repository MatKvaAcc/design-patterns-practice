package com.example.pizzaAssembly;

import com.example.pizzaAssembly.OvenDevice.OvenMode;

// Design Pattern - Facade
public class OvenDeviceFacade {
    private OvenDevice device;

    public OvenDeviceFacade(OvenDevice device) {
        this.device = device;
    }

    public void cookPizza() {
        device.turnOn();
        device.setMode(OvenMode.PIZZA);
        device.setTemperatureC(200);
        device.setTimer(10);
        device.turnOff();
    }
}
