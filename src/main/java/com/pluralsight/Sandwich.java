package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.RegularToppings;
import com.pluralsight.enums.SandwichSize;

import java.util.ArrayList;
import java.util.List;

public class Sandwich implements Priceable {
    private SandwichSize size;
    private BreadType breadType;
    private boolean toasted;

    private ArrayList<Toppings> regularToppings = new ArrayList<>();
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<Cheese> cheeses = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();

    public Sandwich(SandwichSize size, BreadType breadType, boolean toasted,
                    ArrayList<Toppings> regularToppings, ArrayList<Meat> meats,
                    ArrayList<Cheese> cheeses, ArrayList<Sauce> sauces) {
        this.size = size;
        this.breadType = breadType;
        this.toasted = toasted;
        this.regularToppings = regularToppings;
        this.meats = meats;
        this.cheeses = cheeses;
        this.sauces = sauces;
    }
//region getters & setters
    public SandwichSize getSize() {
        return size;
    }

    public void setSize(SandwichSize size) {
        this.size = size;
    }

    public BreadType getBreadType() {
        return breadType;
    }

    public void setBreadType(BreadType breadType) {
        this.breadType = breadType;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public ArrayList<Toppings> getRegularToppings() {
        return regularToppings;
    }

    public void setRegularToppings(ArrayList<Toppings> regularToppings) {
        this.regularToppings = regularToppings;
    }

    public ArrayList<Meat> getMeats() {
        return meats;
    }

    public void setMeats(ArrayList<Meat> meats) {
        this.meats = meats;
    }

    public ArrayList<Cheese> getCheeses() {
        return cheeses;
    }

    public void setCheeses(ArrayList<Cheese> cheeses) {
        this.cheeses = cheeses;
    }

    public ArrayList<Sauce> getSauces() {
        return sauces;
    }

    public void setSauces(ArrayList<Sauce> sauces) {
        this.sauces = sauces;
    }
    //endregion

    @Override
    public double getPrice() {
        return 0;
    }





}
