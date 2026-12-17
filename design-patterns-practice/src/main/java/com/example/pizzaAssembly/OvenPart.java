package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;

public class OvenPart extends AbstractAssemblyChainPart {
    private OvenDeviceFacade ovenDevice;

    public OvenPart(AbstractAssemblyChainPart next, OvenDeviceFacade ovenDeviceFacade) {
        super(next);
        this.ovenDevice = ovenDeviceFacade;
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        System.out.println("Cooking pizza");
        ovenDevice.cookPizza();
        System.out.println("Finished cooking pizza");
    }
    
}
