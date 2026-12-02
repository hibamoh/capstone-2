package com.pluralsight;

public class Chip implements Priceable {

    private String chipType;

    @Override
    public double getPrice() {
        return 1.50;
    }
}
