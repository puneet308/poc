package com.incedo.cargo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the cargo details:");
        System.out.println("Enter the name");
        String name = sc.nextLine();

        System.out.println("Enter the description");
        String description = sc.nextLine();

        System.out.println("Enter the length");
        double length = sc.nextDouble();

        System.out.println("Enter the width");
        double width = sc.nextDouble();

        // Object creation
        Cargo cargoObject = new Cargo();

        // Setting values using setters
        cargoObject.setName(name);
        cargoObject.setDescription(description);
        cargoObject.setLength(length);
        cargoObject.setWidth(width);

        System.out.println("The cargo details are:");

        // Displaying details
        cargoObject.displayCargoDetails();

        sc.close();
    }
}