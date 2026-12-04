package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        Order order;
        System.out.println
                ("  _._     _,-'\"\"`-._\n" +
                        "(,-.`._,'(       |\\`-/|\n" +
                        "    `-.-' \\ )-`( , o o)\n" +
                        "          `-    \\`_`\"'-");
        System.out.println();
        System.out.println("Welcome to Meow & Munch, feline hungry?");
        System.out.println();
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
                case 1 ->  order = new Order();
                case 2 -> {
                    exit = true;
                    System.out.println("you've got to be kitten me?!");
                }
                default -> System.out.println("er.. you have to choose 1 or 2.. ");
            }
        } while (!exit);

        }



}

