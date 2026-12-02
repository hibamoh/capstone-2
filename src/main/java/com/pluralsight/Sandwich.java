package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.RegularToppings;
import com.pluralsight.enums.SandwichSize;

import java.util.ArrayList;
import java.util.List;

public class Sandwich implements Priceable {
    private SandwichSize size;
    private BreadType breadType;
    private boolean toasted;
    private ArrayList<Toppings> regularToppings = new ArrayList<>();
    private ArrayList<Meat> meats = new ArrayList<>();



    @Override
    public double getPrice() {
        return 0;
    }





}
