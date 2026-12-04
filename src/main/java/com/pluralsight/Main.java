package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.enums.*;

public class Main {
    public static void main(String[] args) {
        Sandwich s = new Sandwich(SandwichSize.LARGE, BreadType.WHEAT, true);
        s.addMeat(new Meat(MeatType.BACON,false));
        s.addMeat(new Meat(MeatType.ROAST_BEEF, false));
        s.addCheese(new Cheese(CheeseType.CHEDDAR, true));
        System.out.println(s.toString());
// Expected output: LARGE WHEAT, Meats: TURKEY, HAM, Cheeses: CHEDDAR(Extra)

    }
}
