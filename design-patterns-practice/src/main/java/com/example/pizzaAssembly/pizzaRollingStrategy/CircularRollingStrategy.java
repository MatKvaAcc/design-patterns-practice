package com.example.pizzaAssembly.pizzaRollingStrategy;

public class CircularRollingStrategy extends PizzaRollingStrategy {

    @Override
    public void execute() {
        System.out.println("Rolling pizza into a circle");
    }
}
