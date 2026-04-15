package com.pluralsight;

import java.util.Scanner;

public class AddressDisplay {
    static Scanner scanner = new Scanner(System.in);
    static StringBuilder addresses = new StringBuilder();

    public static void main(String[] args) {

        System.out.println("Please provide the following information:");

        String name = getInput("Full name: ");
        String billingStreet = getInput("Billing Street: ");
        String billingCity = getInput("Billing City: ");
        String billingState = getInput("Billing State: ");

//      Zip is purposefully a string in case user inputs zip+4
        String billingZip = getInput("Billing Zip: ");

        String shippingStreet = getInput("Shipping Street: ");
        String shippingCity = getInput("Shipping City: ");
        String shippingState = getInput("Shipping State: ");
        String shippingZip = getInput("Shipping Zip: ");
    }

    public static String getInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }


    public static StringBuilder createAddress(String addressType, String street, String city, String state, String zip) {
        StringBuilder billingAddress = new StringBuilder();

        billingAddress.append(addressType);
        billingAddress.append(" Address:\n");
        billingAddress.append(street);
        billingAddress.append("\n");
        billingAddress.append(city);
        billingAddress.append(", ");
        billingAddress.append(state);
        billingAddress.append(" ");
        billingAddress.append(zip);
        return billingAddress;

    }

}
