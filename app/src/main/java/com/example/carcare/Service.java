package com.example.carcare;

public class Service {
    private final String name;
    private final String description;
    private final String price;
    private final String duration;

    public Service(String name, String description, String price, String duration) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.duration = duration;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public String getDuration() { return duration; }
}
