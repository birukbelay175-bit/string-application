package com.pluralsight;

public class Reciept {
    public static void main(String[] args) {

        // 1. Create variables for name and price
        String itemName = "apples";
        double itemPrice = 7.10;

        // 2. Create a quantity variable
        int quantity = 3;

        // 3. Build and print the sentence
        // We use "sout" then Tab to type this fast!
        System.out.println("You bought " + quantity + " " + itemName + " for $" + itemPrice);

    }
}