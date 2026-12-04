package com.pluralsight;

import com.pluralsight.enums.DrinkFlavor;
import com.pluralsight.enums.DrinkSize;
import com.pluralsight.enums.SandwichSize;

public class Drink implements Priceable {
private DrinkSize size;
private DrinkFlavor flavor;


    public Drink(DrinkSize size, DrinkFlavor flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(DrinkFlavor flavor) {
        this.flavor = flavor;
    }

    @Override
    public double getPrice() {
        double total = 0;
        switch (size){
            case SMALL -> total = 2.00;
            case MEDIUM -> total = 2.50;
            case LARGE -> total = 3.00;
            default -> {
                return 0;
            }
        }

        return total;
    }

    @Override
    public String toString() {
        return size + " "+"Drink " + flavor;
    }
}
