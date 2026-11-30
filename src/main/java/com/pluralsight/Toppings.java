package com.pluralsight;

import com.pluralsight.enums.RegularToppings;

public class Toppings {
    private String name;
    private RegularToppings topping;
    private boolean toasted;

    public Toppings(String name, RegularToppings topping, boolean toasted) {
        this.name = name;
        this.topping = topping;
        this.toasted = toasted;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RegularToppings getTopping() {
        return topping;
    }

    public void setTopping(RegularToppings topping) {
        this.topping = topping;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }
}
