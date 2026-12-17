package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;
import com.example.requestBuilder.ingredientTypes.CheeseType;

public class CheeseDispenserPart extends AbstractAssemblyChainPart {

    public CheeseDispenserPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        if (pizzaRequest.cheese() == CheeseType.NONE) {
            return;
        }

        System.out.println(String.format("Dispensed %s cheese", pizzaRequest.cheese()));
    }
    
}
