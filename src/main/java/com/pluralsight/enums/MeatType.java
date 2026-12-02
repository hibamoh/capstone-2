package com.pluralsight.enums;

import com.pluralsight.Priceable;
import com.pluralsight.Sandwich;

public enum MeatType {
    STEAK(1.00, 2.00, 3.00),
    HAM(1.00, 2.00, 3.00),
    SALAMI(1.00, 2.00, 3.00),
    ROAST_BEEF(1.00, 2.00, 3.00),
    CHICKEN(1.00, 2.00, 3.00),
    BACON(1.00, 2.00, 3.00);

    private final double smallPrice;
    private final double mediumPrice;
    private final double largePrice;

    MeatType(double small, double medium, double large) {
        this.smallPrice = small;
        this.mediumPrice = medium;
        this.largePrice = large;
    }

    public double getPrice(SandwichSize size) {
        switch (size) {

        }
    }

}