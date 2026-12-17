package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;
import com.example.requestBuilder.ingredientTypes.SauceType;

public class SauceDispenserPart extends AbstractAssemblyChainPart {

    public SauceDispenserPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        if (pizzaRequest.sauce() == SauceType.NONE) {
            return;
        }

        System.out.println(String.format("Dispensing %s pizza sauce", pizzaRequest.sauce()));
    }
    
}
