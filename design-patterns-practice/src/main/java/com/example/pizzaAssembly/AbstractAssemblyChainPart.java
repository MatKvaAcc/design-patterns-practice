package com.example.pizzaAssembly;

import com.example.requestBuilder.PizzaRequest;

// Design Pattern - Chain of Responsibility
// Design Pattern - Template Method
public abstract class AbstractAssemblyChainPart {
    private AbstractAssemblyChainPart next = null;

    public AbstractAssemblyChainPart(AbstractAssemblyChainPart next) {
        this.next = next;
    }

    public void handle(PizzaRequest pizzaRequest) {
        doHandle(pizzaRequest);
        if (next != null) {
            next.handle(pizzaRequest);
        }
    }

    public void setNext(AbstractAssemblyChainPart next) { this.next = next; }

    protected abstract void doHandle(PizzaRequest pizzaRequest);
}
