
# Meow & Munch 𑄝੭  Deli POS
                            ╱|、
                          (˚ˎ 。7  
                           |、˜〵          
                          じしˍ,)ノ
  
## Project Description

Meow & Munch is Point of Sale (POS) application designed for a customizable sandwich shop. The application allows customers to create their own sandwiches, select toppings, add drinks and chips, and complete their orders.

The application automatically calculates the price of each item based on the customer's selections, displays an order summary, and generates a receipt that is saved to a text file.


## Main Features

- Cat-themed interactive console application.
- Customizable sandwiches with three different sizes.
- Selection of meats, cheeses, regular toppings, and sauces.
- Extra meat and cheese options with additional pricing.
- Prevention of duplicate topping selections.
  

## Object-Oriented Programming

The application uses a `Priceable` interface that is implemented by the `Sandwich`, `Drink`, and `Chip` classes.

This allows the `Order` class to store different types of purchasable items within a single ArrayList of Priceable objects.
Each object provides its own implementation of the `getPrice()` method.

Enumerations are also used throughout the application to define available sandwich sizes, bread types, and toppings.

## Interesting Piece of Code

One of the most interesting pieces of code I developed was...

```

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

```


## UML Class Diagram

The UML class diagram represents the structure of the application and the relationships between its classes, interfaces, and enumerations.




<img width="491" height="651" alt="image" src="https://github.com/user-attachments/assets/9d1dc8a0-ce5f-4561-b54f-7e3268deef4a" />

## How to Run 
1. Clone or download this GitHub repository.
2. Open the project in IntelliJ.
3. Make sure you have a compatible Java JDK.
4. Make sure a `receipts` folder exists in the project's working directory.
5. Navigate to `Main.java` inside the `com.pluralsight` package.
6. Run the `main()` method.
7. Follow the instructions displayed in the console to create and customize your order.
8. Complete the checkout process and view your generated receipt in the `receipts` folder.


## Future Improvements

- Break down larger methods into smaller, reusable methods.
- Develop a better user interface.
- Improve receipt formatting and presentation.
- do not take a break... rest is for the wicked.

## Acknowledgments
Shout out to the manager of the deli. could not have made it with out him. he purr-reviewed all my work... haha get it... 
ha. ha

<img width="395" height="435" alt="image" src="https://github.com/user-attachments/assets/9efbcd45-4476-492e-b238-74585cc73d8c" />

<img width="369" height="424" alt="image" src="https://github.com/user-attachments/assets/ca473fe2-6c8f-4b98-abe8-40cdd1c27296" />





*We hope you enjoyed your purr-chase!* 🐱


