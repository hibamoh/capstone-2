package com.pluralsight;


import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import com.pluralsight.enums.*;

public class ReceiptGenerator {
    public void saveOrder(Order order){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");

        String dateTime = now.format(formatter);
        String fileName = "receipts/" + dateTime + ".txt";

        String receiptContent = "";

        receiptContent += "₊˚ ✧ ━━━━⊱⋆⊰━━━━ ✧ ₊˚\n";
        receiptContent += "Meow & Munch\n";
        receiptContent += "Date: " + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss \n"));
        receiptContent += String.format("%-30s %10s%n", "Item", "Price"); //left-aligned w 30 spaces, $, price right-aligned w 9 characters
        receiptContent += "⊹₊˚‧︵‿₊⊱·✶·⊰₊‿︵‧˚₊⊹\n";

        ArrayList<Priceable> items = order.getItems();

        for (Priceable p : items) {
            String itemName = p.toString();
            double price = p.getPrice();

            receiptContent += String.format("%-30s $%9.2f%n", itemName, price);
        }
            receiptContent += "⊹₊˚‧︵‿₊⊱·✶·⊰₊‿︵‧˚₊⊹\n";
            receiptContent += String.format("%-30s $%9.2f%n", "TOTAL", order.getTotalPrice());

        try {
            FileWriter fileWriter = new FileWriter(fileName);
                fileWriter.write(receiptContent);
                fileWriter.close();
            System.out.println("your purr-chase was saved! check " + fileName + " " +"to see it");
        } catch (IOException e) {
            System.out.println("yeowwch.. there was an error saving the receipt... " +" " + e.getMessage());
        }
    }

}
