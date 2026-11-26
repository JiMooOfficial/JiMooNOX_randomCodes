package com.example;

public class Ingredient {
    private String name = new String(), category = new String();
    private double price, calories;
    private boolean required;

    public Ingredient(String name, double price, double calories, String category, boolean required) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.required = required;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public double getCalories() {
        return calories;
    }

    public boolean isRequired() {
        return required;
    }
}
