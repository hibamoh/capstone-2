package com.pluralsight;

import com.pluralsight.enums.RegularToppings;

public class Toppings {
    private RegularToppings regularTopping;

    public Toppings(RegularToppings topping) {
        this.regularTopping = topping;
    }

    public RegularToppings getRegularTopping() {
        return regularTopping;
    }

    public void setRegularTopping(RegularToppings regularTopping) {
        this.regularTopping = regularTopping;
    }
}




