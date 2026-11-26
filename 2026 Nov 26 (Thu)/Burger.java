package com.example;
import java.util.ArrayList;
import java.util.List;

public class Burger {
    private String burgerName;
    private List<Ingredient> ingredients = new ArrayList<>();

    public Burger(String burgerName, List<Ingredient> ingredients) {
        this.burgerName = burgerName;
        this.ingredients = ingredients;
        if (ingredients != null) {
            for (Ingredient item : ingredients) {
                addIngredient(item);
            }
        }
    }

    public String getBurgerName() {
        return burgerName;
    }

    public List<Ingredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public boolean hasIngredient(Ingredient item) {
        if (item == null || item.getName() == null) {
            return false;
        }
        for (Ingredient current : ingredients) {
            if (current.getName().equalsIgnoreCase(item.getName())) {
                return true;
            }
        }
        return false;
    }

    public boolean addIngredient(Ingredient item) {
        if (item == null || item.getName() == null || hasIngredient(item) || item.getCategory().equalsIgnoreCase("patty")) {
            return false;
        } else {
            ingredients.add(item);
            return true;
        }
    }

    public boolean removeIngredient(Ingredient item) {
        if (item.isRequired() || item == null) {
            return false;
        }
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).getName().equalsIgnoreCase(item.getName())) {
                ingredients.remove(i);
                return true;
            }
        }
        return false;
    }

    public double calculatePrice() {
        double total =  0.0;
        for (Ingredient current : ingredients) {
            total += current.getPrice();
        }
        return total;
    }

    public double calculateCalories() {
        double total =  0.0;
        for (Ingredient current : ingredients) {
            total += current.getCalories();
        }
        return total;
    }

    public String getSummary(int quantity) {
        StringBuilder sb = new StringBuilder();
        sb.append("Burger: ").append(burgerName).append("\n");
        sb.append("Ingredients:\n");
        for (Ingredient item : ingredients) {
            sb.append(" - ").append(item.getName())
              .append(String.format(" (RM%.2f, %.0f kcal)", item.getPrice(), item.getCalories()))
              .append(item.isRequired() ? " [Required]" : "")
              .append("\n");
        }
        sb.append("Quantity: ").append(quantity).append("\n");
        sb.append(String.format("Unit Price: RM%.2f | Total Price: RM%.2f\n", calculatePrice(), calculatePrice() * quantity));
        sb.append(String.format("Unit Calories: %.0f kcal | Total Calories: %.0f kcal", calculateCalories(), calculateCalories() * quantity));
        return sb.toString();
    }
}
