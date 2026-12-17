package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;

public class DoughDispenserPart extends AbstractAssemblyChainPart {

    public DoughDispenserPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        System.out.println(
            String.format("Dispensed %s dough", pizzaRequest.dough())
        );
    }
    
}
