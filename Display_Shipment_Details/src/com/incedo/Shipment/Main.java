package com.incedo.Shipment;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of shipments :");
		int n = sc.nextInt();
		sc.nextLine();

		Shipment[] shipments = new Shipment[n];

		for (int i = 0; i < n; i++) {
			System.out.println("Enter the shipment " + (i + 1) + " details");

			System.out.println("Enter the shipper name :");
			String shipperName = sc.nextLine();

			System.out.println("Enter the mode of transportation :");
			String mode = sc.nextLine();

			System.out.println("Enter the total weight :");
			Float weight = sc.nextFloat();
			sc.nextLine();

			System.out.println("Enter the arrival port :");
			String arrival = sc.nextLine();

			System.out.println("Enter the departure port :");
			String departure = sc.nextLine();

			shipments[i] = Shipment.createNewShipment(shipperName, mode, weight, arrival, departure);
		}

		System.out.println("Shipment details are");
		System.out.printf("%-15s%-25s%-30s%-15s%-20s%s\n", "Id", "Shippername", "Mode of transportation",
				"Total weight", "Arrival port", "Departure port");

		for (Shipment s : shipments) {
			System.out.println(s);
		}

		sc.close();
	}
}