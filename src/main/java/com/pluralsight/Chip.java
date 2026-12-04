package com.pluralsight;

public class Chip implements Priceable {

    private String chipType;

    public Chip(String chipType) {
        this.chipType = chipType;
    }

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String toString() {
        return chipType + "Chips";
    }
}
