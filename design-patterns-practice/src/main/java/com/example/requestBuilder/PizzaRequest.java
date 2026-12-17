package com.example.requestBuilder;

import java.util.SortedMap;
import java.util.TreeMap;

import com.example.pizzaAssembly.pizzaRollingStrategy.PizzaRollingStrategy;
import com.example.requestBuilder.ingredientTypes.CheeseType;
import com.example.requestBuilder.ingredientTypes.DoughType;
import com.example.requestBuilder.ingredientTypes.IngredientType;
import com.example.requestBuilder.ingredientTypes.SauceType;

public record PizzaRequest (
    SortedMap<IngredientType, Integer> ingredients,
    DoughType dough,
    PizzaRollingStrategy shapeStrategy,
    SauceType sauce,
    CheeseType cheese
)
{ }
