package com.incedo.cargo;

public class Cargo {

    // Private member variables
    private String name;
    private String description;
    private double width;
    private double length;

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    // Method to display cargo details
    public void displayCargoDetails() {
        System.out.println("Name : " + name);
        System.out.println("Description : " + description);
        System.out.println("Length : " + length + " cm");
        System.out.println("Width : " + width + " cm");
    }
}