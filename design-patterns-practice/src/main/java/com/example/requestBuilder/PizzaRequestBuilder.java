package com.example.requestBuilder;

import java.util.SortedMap;
import java.util.TreeMap;

import com.example.pizzaAssembly.pizzaRollingStrategy.PizzaRollingStrategy;
import com.example.requestBuilder.ingredientTypes.*;

// Design Pattern - Builder
public class PizzaRequestBuilder {
    private SortedMap<IngredientType, Integer> ingredients = new TreeMap<>();
    private DoughType dough;
    private PizzaRollingStrategy pizzaRollingStrategy;
    private SauceType sauce;
    private CheeseType cheese;

    public PizzaRequestBuilder setDough(DoughType dough) {
        this.dough = dough;
        return this;
    }

    public PizzaRequestBuilder setRollingStrategy(PizzaRollingStrategy strategy) {
        this.pizzaRollingStrategy = strategy;
        return this;
    }

    public PizzaRequestBuilder setSauce(SauceType sauce) {
        this.sauce = sauce;
        return this;
    }

    public PizzaRequestBuilder setCheese(CheeseType cheese) {
        this.cheese = cheese;
        return this;
    }

    public PizzaRequestBuilder addIngredient(IngredientType ingredient, int count) {
        ingredients.put(ingredient, count);
        return this;
    }

    public PizzaRequest build() {
        PizzaRequest result = new PizzaRequest(ingredients,
            dough,
            pizzaRollingStrategy,
            sauce,
            cheese
        );
        ingredients = new TreeMap<>();
        return result;
    }
}
