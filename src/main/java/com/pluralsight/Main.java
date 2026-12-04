package com.pluralsight;

import com.pluralsight.enums.*;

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
                case 2 -> addDrinkToOrder(myScanner,order);
                case 3 -> addChipToOrder(myScanner,order);
                case 4 -> getTheBill(myScanner,order);
                case 0 -> {
                    exit = true;
                    System.out.println("you've got to be kitten me?!");

                }
                default -> {
                    System.out.println("er.. you have to choose 1 or 2.. ");
                    return;
                }
            }
        } while (!exit);

    }

    private static void getTheBill(Scanner myScanner, Order order) {
        ReceiptGenerator generator = new ReceiptGenerator();
        generator.saveOrder(order);
    }

    private static void addChipToOrder(Scanner myScanner, Order order) {
        System.out.println("""
                Which chip would you like?
                1) Doritos
                2) Lays
                3) Popcorn
                4) Sun Chips
                """);
        int userChip = myScanner.nextInt();
        ChipType chipType = null;
        switch (userChip){
            case 1 -> chipType = ChipType.DORITOS;
            case 2 -> chipType = ChipType.LAYS;
            case 3 -> chipType = ChipType.POPCORN;
            case 4 -> chipType = ChipType.SUN_CHIPS;
            default -> {
                System.out.println("choose 1-4 silly");
                return;
            }
        }
        Chip chip = new Chip(chipType);
        order.addItem(chip);
        System.out.println("your chip has been added");

        // DORITOS,LAYS,POPCORN,SUN_CHIPS
    }

    private static void addDrinkToOrder(Scanner myScanner, Order order) {
        System.out.println("What size drink would you like..?");
        System.out.println("1) SMALL 2) MEDIUM 3) LARGE");
        int sizeInput = myScanner.nextInt();
        DrinkSize size = null;
        switch (sizeInput) {
            case 1 -> size = DrinkSize.SMALL;
            case 2 -> size = DrinkSize.MEDIUM;
            case 3 -> size = DrinkSize.LARGE;
            default -> {
                System.out.println("please choose 1-3");
                return;
            }
        }
        System.out.println("What flavor would you like?");
        System.out.println("""
                1) Fanta
                2) Sprite
                3) Water
                4) Coke
                5) Ginger Ale
                """);
        int drinkFlavor = myScanner.nextInt();
        DrinkFlavor flavor = null;

        switch (drinkFlavor){
            case 1 -> flavor = DrinkFlavor.FANTA;
            case 2 -> flavor = DrinkFlavor.SPRITE;
            case 3 -> flavor = DrinkFlavor.WATER;
            case 4 -> flavor = DrinkFlavor.COKE;
            case 5 -> flavor = DrinkFlavor.GINGER;
            default -> {
                System.out.println("you need to choose a number 1-5");
                return;
            }
        }

    Drink drink = new Drink(size,flavor);
        order.addItem(drink);
        System.out.println("your " +flavor+ " drink has been added");

    }

    // dave if you read this please I know this is so long, but i did not have the time to sit there and break it apart
    // given more time I would make separate methods for all the toppings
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
            default -> {
                System.out.println("please choose 1-3");
                return;
            }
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
            default -> {
                System.out.println("please choose 1-4");
                return;
            }

        }

        System.out.println("toasted? (true/false) keep lowercase");
        boolean toasted = myScanner.nextBoolean();

        Sandwich sandwich = new Sandwich(size,breadType,toasted);

        boolean done = false;

        do{
            System.out.println("""
                    Meow-bys... we have the meats
                    1) Steak
                    2) Ham
                    3) Salam-i
                    4) Roast Beef
                    5) Chicken
                    6) Bacon (Turkey)
                    0) No more meats
                    """);

            int meatInput = myScanner.nextInt();
            MeatType meatType = null;

            switch (meatInput){
                case 1 -> meatType = MeatType.STEAK;
                case 2 -> meatType = MeatType.HAM;
                case 3 -> meatType = MeatType.SALAMI;
                case 4 -> meatType = MeatType.ROAST_BEEF;
                case 5 -> meatType = MeatType.CHICKEN;
                case 6 -> meatType = MeatType.BACON;
                case 0 -> {
                    done= true;
                    continue;
                }
                default -> {
                    System.out.println("invalid selection, choose 0-6");
                    continue;
                }
            }

            System.out.println("Would you like extra?" + meatType +"? (true/false)");
            boolean extra = myScanner.nextBoolean();

            Meat meat = new Meat(meatType,extra);
            sandwich.addMeat(meat);

        } while (!done);
// cheese
        done = false;

        do{
            System.out.println("""
                    Are my jokes too cheesy?
                    1) American
                    2) Provolone
                    3) Cheddar
                    4) Swiss
                    0) No more cheese
                    """);

            int cheeseInput = myScanner.nextInt();
            CheeseType cheeseType = null;

            switch (cheeseInput){
                case 1 -> cheeseType = CheeseType.AMERICAN;
                case 2 -> cheeseType = CheeseType.PROVOLONE;
                case 3 -> cheeseType = CheeseType.CHEDDAR;
                case 4 -> cheeseType = CheeseType.SWISS;
                case 0 -> {
                    done= true;
                    continue;
                }
                default -> {
                    System.out.println("invalid selection, choose 0-4");
                    continue;
                }
            }

            System.out.println("Would you like extra?" + cheeseType +"? (true/false)");
            boolean extra = myScanner.nextBoolean();

            Cheese cheese = new Cheese(cheeseType,extra);
            sandwich.addCheese(cheese);

        } while (!done);

        // reg toppings

        done = false;
        do{
            System.out.println("""
                    The regular degulars
                    1) Lettuce
                    2) Peppers
                    3) Onions
                    4) Tomatoes
                    5) Jalapenos
                    6) Cucumbers
                    7) Pickles
                    8) Guacamole
                    9) Mushrooms
                    0) No more toppings
                    """);

            int regTopping = myScanner.nextInt();
            RegularToppings toppingType = null;

            switch (regTopping){
                case 1 -> toppingType = RegularToppings.LETTUCE;
                case 2 -> toppingType = RegularToppings.PEPPERS;
                case 3 -> toppingType = RegularToppings.ONIONS;
                case 4 -> toppingType = RegularToppings.TOMATOES;
                case 5 -> toppingType = RegularToppings.JALAPENOS;
                case 6 -> toppingType = RegularToppings.CUCUMBERS;
                case 7 -> toppingType = RegularToppings.PICKLES;
                case 8 -> toppingType = RegularToppings.GUACAMOLE;
                case 9 -> toppingType = RegularToppings.MUSHROOMS;
                case 0 -> {
                    done= true;
                    continue;
                }
                default -> {
                    System.out.println("invalid selection, choose 0-9");
                    continue;
                }
            }

            Toppings toppings = new Toppings(toppingType);
            sandwich.addToppings(toppings);

        } while (!done);

        // sauces
        done = false;
        do{
            System.out.println("""
                    I'm saucy.
                    1) Mayo
                    2) Mustard
                    3) Ketchup
                    4) Italian
                    5) Thousand Island
                    6) Vinaigrette
                    7) Au Jus
                    0) No more sauces
                    """);

            int userSauce = myScanner.nextInt();
            SauceType sauceType = null;


            switch (userSauce){
                case 1 -> sauceType = SauceType.MAYO;
                case 2 -> sauceType = SauceType.MUSTARD;
                case 3 -> sauceType = SauceType.KETCHUP;
                case 4 -> sauceType = SauceType.ITALIAN;
                case 5 -> sauceType = SauceType.THOUSAND_ISLAND;
                case 6 -> sauceType = SauceType.VINAIGRETTE;
                case 7 -> sauceType = SauceType.AU_JUS;
                case 0 -> {
                    done= true;
                    continue;
                }
                default -> {
                    System.out.println("invalid selection, choose 0-7");
                    continue;
                }
            }

            System.out.println("do you want sauce on the side? (true/false) ");
            boolean sauceOnTheSide;
            sauceOnTheSide = myScanner.nextBoolean();

            Sauce sauce = new Sauce(sauceType,sauceOnTheSide);
            sandwich.addSauce(sauce);


        } while (!done);

    order.addItem(sandwich);
        System.out.println("your sandwich was added!");

    }




}

