package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.MeatType;
import com.pluralsight.enums.RegularToppings;
import com.pluralsight.enums.SandwichSize;

import java.util.ArrayList;

public class Sandwich implements Priceable {
    private SandwichSize size;
    private BreadType breadType;
    private boolean toasted;

    // these are not in the constructor  because not every sandwich needs this.
    private ArrayList<Toppings> regularToppings = new ArrayList<>();
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<Cheese> cheeses = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();

    public Sandwich(SandwichSize size, BreadType breadType, boolean toasted) {
        this.size = size;
        this.breadType = breadType;
        this.toasted = toasted;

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
// takes in Meat object + iterates through the existing list of meats
    public void addMeat(Meat meat){
        for(Meat m : this.meats){
            if (m.getMeatType() == meat.getMeatType()){ // prevents duplicates
                return;
            }
        }
        this.meats.add(meat);
    }

    public void addCheese(Cheese cheese){
        for (Cheese c : this.cheeses){
            if(c.getCheese() == cheese.getCheese()){
                return;
            }
        }
        this.cheeses.add(cheese);
    }

    public void addToppings(Toppings toppings){
        for(Toppings t : regularToppings){
            if (t.getRegularTopping() == toppings.getRegularTopping()){
                return;
            }
        }
        this.regularToppings.add(toppings);
    }

    public void addSauce(Sauce sauce){
        for (Sauce s : this.sauces){
            if(s.getSauce() == sauce.getSauce()){
    return;
            }
        }
        this.sauces.add(sauce);
    }

    public double getBasePrice(){
        double basePrice = 0.0;
        switch (size){
            case SMALL -> basePrice = 5.50;
            case MEDIUM -> basePrice = 7.00;
            case LARGE -> basePrice = 8.50;
        }
        return basePrice;
    }

    @Override
    public double getPrice() {
        double total = getBasePrice();

        for(Meat m : meats){
            total += m.getPrice(size);
        }

        for (Cheese c: cheeses){
            total += c.getPrice(size);
        }
        return total;
    }

    // string representation of the sandwich
    // toString is a method inherited from java object class
    @Override
    public String toString() {
        String result = size + " " + breadType;

        if(!meats.isEmpty()){ // if there is something in the meats arraylist
            result += ", Meats: "; // add it to the final result

            for(int i = 0; i < meats.size(); i++){
                result += meats.get(i).getMeatType().name();

                if(i < meats.size() -1){ // essentially it will keep adding a comma up until the point the index is bigger than the size
                    result += ", ";
                }
            }


        }
        // adds cheeses if there are any
        if (!cheeses.isEmpty()) {
            result += ", Cheeses: ";
            for (int i = 0; i < cheeses.size(); i++) {
                result += cheeses.get(i).getCheese().name();
                if (cheeses.get(i).isExtra()) {
                    result += "(Extra)";
                }
                // Add comma if it's not the last item
                if (i < cheeses.size() - 1) {
                    result += ", ";
                }
            }
        }

        if (!sauces.isEmpty()) {
            result += ", Cheese: ";
            for (int i = 0; i < sauces.size(); i++) {
                result += sauces.get(i).getSauce().name();

                if (i < sauces.size() - 1) {
                    result += ", ";
                }
            }
        }

        if (!regularToppings.isEmpty()) {
            result += ", Regular Toppings: ";
            for (int i = 0; i < regularToppings.size(); i++) {
                result += regularToppings.get(i).getRegularTopping().name();

                if (i < regularToppings.size() - 1) {
                    result += ", ";
                }
            }
        }

        if (!sauces.isEmpty()) {
            result += ", Sauces: ";

            for (int i = 0; i < sauces.size(); i++) {

                result += sauces.get(i).getSauce().name();

                if (sauces.get(i).isOnTheSide()) {
                    result += " (On the side)";
                }

                if (i < sauces.size() - 1) {
                    result += ", ";
                }
            }
        }

        return result;

    }

}
