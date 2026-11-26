package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainTest extends Application {
    private List<Ingredient> availableIngredients;
    private Burger currentBurger;
    private Label feedbackLabel = new Label("Please select a burger first~");
    private Label currentBurgerLabel = new Label("Current burger: None");
    private Ingredient bun;
    private Ingredient beefPatty;
    private Ingredient fishPatty;
    private Ingredient chickenPatty;
    private TextArea summaryArea;
    private TextField quantityField;

    public void initIngredients() {
        availableIngredients = new ArrayList<>();
        bun = new Ingredient("Bun", 1.0, 150.0, "Base", true);
        beefPatty = new Ingredient("Beef Patty", 4.0, 300.0, "Patty", true);
        fishPatty = new Ingredient("Fish Patty", 3.5, 275.0, "Patty", true);
        chickenPatty = new Ingredient("Chicken Patty", 4.0, 285.0, "Patty", true);
        Ingredient cheese = new Ingredient("Cheese", 1.0, 100.0, "addon", false);
        Ingredient patty = new Ingredient("Patty", 4.0, 300.0, "patty", true);
        Ingredient tomato = new Ingredient("Tomato", 0.5, 70.0, "addon", false);
        Ingredient bbqSauce = new Ingredient("BBQ sauce", 0.5, 80.0, "sauce", false);
        Ingredient onion = new Ingredient("Onion", 0.5, 50.0, "addon", false);
        Ingredient lettuce = new Ingredient("Lettuce", 0.5, 50.0, "addon", false);
        availableIngredients.add(bun);
        availableIngredients.add(cheese);
        availableIngredients.add(patty);
        availableIngredients.add(tomato);
        availableIngredients.add(bbqSauce);
        availableIngredients.add(onion);
        availableIngredients.add(lettuce);
    }

    public Burger createStandardBurger(String burgerType) {
        List<Ingredient> standard = new ArrayList<>();
        standard.add(bun);
        if ("Beef Burger".equals(burgerType)) {
            standard.add(beefPatty);
        } else if ("Fish Burger".equals(burgerType)) {
            standard.add(fishPatty);
        } else if ("Chicken Burger".equals(burgerType)) {
            standard.add(chickenPatty);
        }
        return new Burger(burgerType, standard);
    }

    public GridPane createIngredientGrid(List<Ingredient> ingredients ) {
        int rows = ingredients.size();
        int cols = 2;
        String[][] ingredientTable = new String[rows][cols];
        for (int r = 0; r < rows; r++) {
            Ingredient item = ingredients.get(r);
            for (int c = 0; c < cols; c++) {
                if (c == 0) {
                    ingredientTable[r][c] = item.getName() + (item.isRequired() ? " (Base)" : "");
                } else {
                    ingredientTable[r][c] = String.format("RM%.2f (%.0f kcal)", item.getPrice(), item.getCalories());
                }
            }
        }
        GridPane gridPane = new GridPane();
        gridPane.setHgap(16);
        gridPane.setVgap(8);
        gridPane.setPadding(new Insets(10));
        for (int r = 0; r < rows; r++) {
            Ingredient item = ingredients.get(r);
            for (int c = 0; c < cols; c++) {
                gridPane.add(new Label(ingredientTable[r][c]), c, r);
            }
            Button addBtn = new Button("Add");
            Button removeBtn = new Button("Remove");
            addBtn.setOnAction(e -> handleAddIngredient(item));
            removeBtn.setOnAction(e -> handleRemoveIngredient(item));
            gridPane.add(addBtn, 2, r);
            gridPane.add(removeBtn, 3, r);
        }
        return gridPane;
    }

    private void handleSelectBurger(String burgerType) {
        currentBurger = createStandardBurger(burgerType);
        feedbackLabel.setText("Selected " + burgerType + " with standard bun & patty~");
        updateOrderSummary();
    }

    private void handleAddIngredient(Ingredient item) {
        if (currentBurger == null) {
            feedbackLabel.setText("Invalid operation: Please select a burger first~!");
            return;
        }
        if (currentBurger.addIngredient(item)) {
            feedbackLabel.setText("Added " + item.getName() + "~");
            updateOrderSummary();
        } else {
            feedbackLabel.setText("Cannot add " + item.getName() + ": Already included in the burger~!");
        }
    }

    private void handleRemoveIngredient(Ingredient item) {
        if (currentBurger == null) {
            feedbackLabel.setText("Invalid operation: Please select a burger first~!");
            return;
        }
        if (item.isRequired()) {
            feedbackLabel.setText("Cannot remove " + item.getName() + ": Required base ingredient~!");
            return;
        }
        if (currentBurger.removeIngredient(item)) {
            feedbackLabel.setText("Removed " + item.getName() + "~");
            updateOrderSummary();
        } else {
            feedbackLabel.setText("Cannot remove " + item.getName() + ": Not currently in the burger~!");
        }
    }

    private void updateOrderSummary() {
        summaryArea.setPrefWidth(200);
        summaryArea.setPrefHeight(720);
        if (currentBurger == null) {
            summaryArea.setText("No burger selected yet~");
            return;
        }
        int quantity = parseValidQuantity();
        if (quantity == -1) {
            return;
        }
        summaryArea.setText(currentBurger.getSummary(quantity));
    }
    //idk gemini told me to add this and i googled wth is try catch
    private int parseValidQuantity() {
        try {
            int qty = Integer.parseInt(quantityField.getText().trim());
            if (qty < 1 || qty > 5) {
                feedbackLabel.setText("Invalid quantity: Please enter a whole number between 1 and 5~!");
                return -1;
            }
            return qty;
        } catch (NumberFormatException e) {
            feedbackLabel.setText("Invalid quantity: Please enter a valid integer (1 - 5)~!");
            return -1;
        }
    }

    private void handleClearOrder() {
        currentBurger = null;
        quantityField.setText("1");
        summaryArea.setText("Order cleared~ Please select a burger to start~");
        feedbackLabel.setText("Order has been reset~");
    }

    @Override
    public void start(Stage stage) {
        initIngredients();
        //declare new UIs
        Label selectBorgar = new Label("Select Burger:");
        Button beefBorgar = new Button("Beef Burger");
        Button fishBorgar = new Button("Fish Burger");
        Button chickenBorgar = new Button("Chicken Burger");
        HBox burgerBox = new HBox(10, selectBorgar, beefBorgar, fishBorgar, chickenBorgar);
        GridPane choosePane = new GridPane();
        Label ingredient = new Label("Customize Ingredients:");
        GridPane allIngredientsGrid = createIngredientGrid(availableIngredients);
        Label quantity = new Label("Quantity (1 - 5):");
        quantityField = new TextField("1");
        Button calcBtn = new Button("Calculate Order");
        Button clearBtn = new Button("Clear Order");
        HBox orderControlBox = new HBox(10, quantity, quantityField, calcBtn, clearBtn);
        summaryArea = new TextArea("No burger selected yet~");
        feedbackLabel = new Label("Welcome~! Select a burger to begin~");
        VBox root = new VBox(12, burgerBox, ingredient, allIngredientsGrid, orderControlBox, feedbackLabel, summaryArea);
        Scene choosePage = new Scene(root, 900, 900);
        //put UIs
        choosePane.setAlignment(Pos.CENTER);
        choosePane.setHgap(10);
        choosePane.setVgap(10);
        choosePane.setPadding(new Insets(20));
        burgerBox.setAlignment(Pos.CENTER_LEFT);
        quantityField.setPrefWidth(60);
        orderControlBox.setAlignment(Pos.CENTER_LEFT);
        root.setPadding(new Insets(18));
        //idk just copy paste from Dummy.java
        stage.setScene(choosePage);
        stage.show();
        stage.setTitle("Miku & Rin's Super Borgar!");
        //OnClick or something idk just google "how to make button do OnClick or smth"
        beefBorgar.setOnAction(e -> handleSelectBurger("Beef Burger"));
        fishBorgar.setOnAction(e -> handleSelectBurger("Fish Burger"));
        chickenBorgar.setOnAction(e -> handleSelectBurger("Chicken Burger"));
        calcBtn.setOnAction(e -> {
            if (currentBurger == null) {
                feedbackLabel.setText("Invalid operation: Please select a burger first~!");
                return;
            }
            if (parseValidQuantity() != -1) {
                feedbackLabel.setText("Order calculated successfully~");
                updateOrderSummary();
            }
        });
        clearBtn.setOnAction(e -> handleClearOrder());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
