package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;

public class DoughRollerPart extends AbstractAssemblyChainPart {

    public DoughRollerPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        pizzaRequest.shapeStrategy().execute();
    }
}
