package com.example.pizzaAssembly;

import java.util.Map;

import com.example.requestBuilder.PizzaRequest;
import com.example.requestBuilder.ingredientTypes.IngredientType;

public class IngredientDispenserPart extends AbstractAssemblyChainPart {

    public IngredientDispenserPart(AbstractAssemblyChainPart next) {
        super(next);
    }

    @Override
    protected void doHandle(PizzaRequest pizzaRequest) {
        StringBuilder builder = new StringBuilder("Dispensed the following ingredients onto the pizza:");
        for (var ingredientWithCount : pizzaRequest.ingredients().entrySet()) {
            builder.append('\n');
            builder.append(String.format("%4s", ""));
            builder.append(
                ingredientWithCount.getKey() + ": " + ingredientWithCount.getValue()
            );
        }
        System.out.println(builder.toString());
    }
    
}
