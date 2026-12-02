package com.pluralsight;

import com.pluralsight.enums.CheeseType;
import com.pluralsight.enums.SandwichSize;

public class Cheese {
    private CheeseType cheese;
    private boolean extra;

    public Cheese(CheeseType cheese, boolean extra) {
        this.cheese = cheese;
        this.extra = extra;
    }
//region Getters & Setters
    public CheeseType getCheese() {
        return cheese;
    }

    public void setCheese(CheeseType cheese) {
        this.cheese = cheese;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }
    //endregion

    /**
     *
     * @param size gets the size of the sandwich from the enum.
     * @return price of the cheese, depending on size and extra.
     */
    public double getPrice(SandwichSize size){
        double price = 0.0;
        switch (size){
            case SMALL -> {
                price = .75;
                if(extra) {
                    price += .30;
                }
            }
            case MEDIUM -> {
                price = 1.50;
                if (extra){
                    price += .60;
                }
            }
            case LARGE -> {
                price = 2.25;
                if (extra) {
                    price += .90;
                }
            }
        }
        return price;
    }

}
