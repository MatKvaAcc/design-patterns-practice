package com.example;

import com.example.pizzaAssembly.*;
import com.example.pizzaAssembly.pizzaRollingStrategy.SquareRollingStrategy;
import com.example.requestBuilder.*;
import com.example.requestBuilder.ingredientTypes.*;
import com.example.ui.Button;
import com.example.ui.ButtonListener;

public class Main {
    public static void main(String[] args) {

        // Setup pizza assembly chain
        OvenDeviceFacade oven = new OvenDeviceFacade(new OvenDevice());
        
        AbstractAssemblyChainPart doughDispenserPart = new DoughDispenserPart(null);
        AbstractAssemblyChainPart doughRoller = new DoughRollerPart(null);
        AbstractAssemblyChainPart sauceDispenser = new SauceDispenserPart(null);
        AbstractAssemblyChainPart cheeseDispenser = new CheeseDispenserPart(null);
        AbstractAssemblyChainPart ingredientDispenser = new IngredientDispenserPart(null);
        AbstractAssemblyChainPart ovenPart = new OvenPart(null, oven);
        AbstractAssemblyChainPart boxPackerPart = new PizzaBoxPackerPart(null);
        
        AbstractAssemblyChainPart assemblyChain = doughDispenserPart;
        doughDispenserPart.setNext(doughRoller);
        doughRoller.setNext(sauceDispenser);
        sauceDispenser.setNext(cheeseDispenser);
        cheeseDispenser.setNext(cheeseDispenser);
        cheeseDispenser.setNext(ingredientDispenser);
        ingredientDispenser.setNext(ovenPart);
        ovenPart.setNext(boxPackerPart);

        Button orderButton = new Button("Click to order");
        ButtonListener orderButtonListener = () -> {
            // Create request & handle it
            PizzaRequest request = new PizzaRequestBuilder()
                .setDough(DoughType.REGULAR)
                .setRollingStrategy(new SquareRollingStrategy())
                .setSauce(SauceType.MARINARA)
                .setCheese(CheeseType.MOZZARELLA)
                .addIngredient(IngredientType.PEPPERONI, 12)
                .addIngredient(IngredientType.MUSHROOM, 12)
                .build();

            assemblyChain.handle(request);
        };

        orderButton.subscribe(orderButtonListener);

        // Start request
        orderButton.click();

        orderButton.unsubscribe(orderButtonListener);
    }
}
