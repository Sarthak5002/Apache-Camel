package com.camel.demo.Model;

import java.util.List;

public class Car {
    public int id;
    public String brand;
    public String model;
    public String color;
    public int yearOfManufacture;
    public double price;
    public String fuelType;
    public String transmission;
    public int mileage;
    public boolean available;
    public String registrationDate;
    public List<String> features;
    public Dimensions dimensions;

    public static class Dimensions {
        public double length;
        public double width;
        public double height;
    }
}

