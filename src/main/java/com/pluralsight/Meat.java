package com.pluralsight;

import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.SandwichSize;

public class Meat {
    private MeatType meatType;
    private boolean extra;


    public Meat(MeatType meatType, boolean extra) {
        this.meatType = meatType;
        this.extra = extra;
    }

    public MeatType getMeatType() {
        return meatType;
    }

    public void setMeatType(MeatType meatType) {
        this.meatType = meatType;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    /**
     *
     * @param size takes the sandwich size from the enum
     * @return price of the meat depending on the size and if they wanted extra
     */
    public double getPrice(SandwichSize size){
        double price = 0.0;

        switch (size){
            case SMALL -> {
                price = 1.0;
                if(this.extra){
                    price += 0.50;
                }
            }
            case MEDIUM -> {
                price = 2.0;
                if (this.extra){
                    price += 1.00;
                }
            }
            case LARGE -> {
                price = 3.00;
                if (this.extra){
                    price += 1.50;
                }
            }

        }
        return price;
    }

}

