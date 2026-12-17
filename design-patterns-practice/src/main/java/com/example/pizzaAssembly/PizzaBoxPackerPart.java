package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;

public class PizzaBoxPackerPart extends AbstractAssemblyChainPart {

    public PizzaBoxPackerPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        System.out.println("Placed pizza into a box");
    }
}
