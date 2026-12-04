package com.pluralsight;

import com.pluralsight.enums.BreadType;
import com.pluralsight.enums.SandwichSize;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        Order order = new Order();
        System.out.println
                ("  _._     _,-'\"\"`-._\n" +
                        "(,-.`._,'(       |\\`-/|\n" +
                        "    `-.-' \\ )-`( , o o)\n" +
                        "          `-    \\`_`\"'-");
        System.out.println();
        System.out.println("Welcome to Meow & Munch, feline hungry?");
        System.out.println();
        homeScreen(myScanner,order);
        }
        private static void homeScreen(Scanner myScanner, Order order){
        String menuPrompt = """
                don't be a scaredy cat, try something new!
                1) Start a new order
                2) Exit the application
                """;
        boolean exit = false;
        do {
            System.out.println(menuPrompt);
            int userInput = myScanner.nextInt();

            switch (userInput){
                case 1 ->  orderScreen(myScanner,order);
                case 2 -> {
                    exit = true;
                    System.out.println("you've got to be kitten me?!");
                }
                default -> System.out.println("er.. you have to choose 1 or 2.. ");
            }
        } while (!exit);

        }

    private static void orderScreen(Scanner myScanner, Order order) {
        String menuPrompt = """
                What can we get for you ?!
                1) Add Sandwich
                2) Add Drink
                3) Add Chips
                4) Checkout
                0) Cancel Order
                """;
        boolean exit = false;
        do {
            System.out.println(menuPrompt);
            int userInput = myScanner.nextInt();

            switch (userInput){
                case 1 -> addSandwichToOrder(myScanner,order);
                case 2 -> {
                    exit = true;
                    System.out.println("you've got to be kitten me?!");
                }
                default -> System.out.println("er.. you have to choose 1 or 2.. ");
            }
        } while (!exit);

    }

    private static void addSandwichToOrder(Scanner myScanner, Order order) {
        System.out.println("Select a sandwich size...");
        System.out.println("1) Small \n" +
                           "2) Medium \n " +
                           "3) Large \n");
        int sizeInput = myScanner.nextInt();
        SandwichSize size = null;
        switch (sizeInput){
            case 1 -> size = SandwichSize.SMALL;
            case 2 -> size = SandwichSize.MEDIUM;
            case 3 -> size = SandwichSize.LARGE;
            default -> System.out.println("please choose 1-3");
        }
        System.out.println("Select a Bread Size...");
        System.out.println("1) White 2) Wheat 3) Rye 4) Wrap ");

        int breadInput = myScanner.nextInt();
        BreadType breadType = null;
        switch (breadInput){
            case 1 -> breadType = BreadType.WHITE;
            case 2 -> breadType = BreadType.WHEAT;
            case 3 -> breadType = BreadType.RYE;
            case 4 -> breadType = BreadType.WRAP;
            default -> System.out.println("please choose 1-4");
        }

        System.out.println("toasted? (true/false) keep lowercase");
        boolean toasted = myScanner.hasNextBoolean();

        Sandwich sandwich = new Sandwich(size,breadType,toasted);


    }


}

