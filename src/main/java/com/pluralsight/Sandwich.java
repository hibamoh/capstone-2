package com.pluralsight;

public class Sandwich implements Priceable {
    private SandwichSize size;
    private BreadType breadType;

    @Override
    public double getPrice() {
        return 0;
    }
}
