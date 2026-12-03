package com.pluralsight;

import java.util.ArrayList;

public class Order {

    // because the datatype is priceable, arraylist can hold objects from various classes as long as they implement priceable
    private ArrayList<Priceable> items;

    // everytime a new Order object is created, it will create a new empty arrayList.
    public Order() {
       items = new ArrayList<>() ;
    }
    // any object that implements priceable, adds it to the order
    public void addItem(Priceable item){
        this.items.add(item);
    }

    public ArrayList<Priceable> getItems(){
        return new ArrayList<>(this.items);

    }
    public double getTotalPrice(){
        double total = 0;
        for (Priceable p: items){
            total += p.getPrice();
        }
        return total;
    }





}
