package com.pluralsight;

import java.util.Scanner;

public class AddressDisplay {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Please provide the following information:");

        String name = getInput("Full name: ");
        String billingStreet = getInput("Billing Street: ");
        String billingCity = getInput("Billing City: ");
        String billingState = getInput("Billing State: ");
//      Zip is purposefully a string in case the user inputs zip+4
        String billingZip = getInput("Billing Zip: ");

        StringBuilder builtBillingAddress = createAddress("Billing", billingStreet, billingCity, billingState, billingZip);

        String shippingStreet = getInput("Shipping Street: ");
        String shippingCity = getInput("Shipping City: ");
        String shippingState = getInput("Shipping State: ");
        String shippingZip = getInput("Shipping Zip: ");

        StringBuilder builtShippingAddress = createAddress("Shipping", shippingStreet, shippingCity, shippingState, shippingZip);

        System.out.println("\n");
        displayAddresses(name, builtBillingAddress, builtShippingAddress);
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

    public static void displayAddresses(String name, StringBuilder billingAddress, StringBuilder shippingAddress) {
        StringBuilder addresses;
        addresses = new StringBuilder();

        addresses.append(name);
        addresses.append("\n \n");
        addresses.append(billingAddress);
        addresses.append("\n \n");
        addresses.append(shippingAddress);

        System.out.println(addresses);
    }

}
