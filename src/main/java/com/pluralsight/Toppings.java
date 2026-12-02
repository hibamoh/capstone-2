package com.pluralsight;

import com.pluralsight.enums.RegularToppings;

public class Toppings {
    private RegularToppings topping;

    public Toppings(RegularToppings topping) {
        this.topping = topping;
    }

    public RegularToppings getTopping() {
        return topping;
    }

    public void setTopping(RegularToppings topping) {
        this.topping = topping;
    }
}




