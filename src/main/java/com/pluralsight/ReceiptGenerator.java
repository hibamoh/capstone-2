package com.pluralsight;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptGenerator {
    public void saveOrder(Order order){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");

        String dateTime = now.format(formatter);
        String fileName ="src/main/resources/Receipts" + dateTime + ".txt";

        String receiptContent = "";

        receiptContent += "₊˚ ✧ ━━━━⊱⋆⊰━━━━ ✧ ₊˚\n";
        receiptContent += "Meow & Munch\n";
        receiptContent += "Date: " + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss \n"));
        receiptContent += String.format("%-30s %10s%n", "Item", "Price");
        receiptContent += "⊹₊˚‧︵‿₊⊱·✶·⊰₊‿︵‧˚₊⊹\n";


        try {
            FileWriter fileWriter = new FileWriter(fileName,true);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
