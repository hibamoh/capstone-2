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


}

