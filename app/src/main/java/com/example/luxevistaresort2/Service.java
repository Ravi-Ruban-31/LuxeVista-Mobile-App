package com.example.luxevistaresort2;

public class Service {
    private String name;
    private String description;
    private double price;
    private int imageResId;

    public Service(String name, String description, double price, int imageResId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getImageResId() { return imageResId; }
}
