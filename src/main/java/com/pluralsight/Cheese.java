package com.pluralsight;

import com.pluralsight.enums.CheeseType;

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
}
