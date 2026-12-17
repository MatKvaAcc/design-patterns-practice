package com.example.pizzaAssembly.pizzaRollingStrategy;

public class SquareRollingStrategy extends PizzaRollingStrategy {

    @Override
    public void execute() {
        System.out.println("Rolling pizza into a square");
    }
}
