package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;

import java.util.ArrayList;

public class Sandwich implements Priceable {
    private SandwichSize size;
    private BreadType breadType;
    private boolean toasted;
    private ArrayList<Toppings> toppingsList;



    @Override
    public double getPrice() {
        return 0;
    }
}
