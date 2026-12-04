package com.pluralsight;

import com.pluralsight.enums.ChipType;

public class Chip implements Priceable {

    private ChipType chipType;


    public Chip(ChipType chipType) {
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
