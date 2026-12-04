package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;
import com.pluralsight.enums.*;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();

        Sandwich sandwich = new Sandwich(SandwichSize.SMALL,BreadType.WHEAT,false);
        sandwich.addCheese(new Cheese(CheeseType.AMERICAN,false));

        order.addItem(sandwich);

        Drink drink = new Drink(DrinkSize.LARGE,DrinkFlavor.FANTA);

        order.addItem(drink);

        ReceiptGenerator receiptGenerator = new ReceiptGenerator();

        receiptGenerator.saveOrder(order);
    }
}
