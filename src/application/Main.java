package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    Cart cart = new Cart();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("🛒 Online Shopping Cart System");

        // Product list
        Product[] products = {
            new Product("Laptop", 65000),
            new Product("Smartphone", 25000),
            new Product("Headphones", 3000),
            new Product("Smartwatch", 5000),
            new Product("Keyboard", 1200)
        };

        VBox productLayout = new VBox(10);
        productLayout.setPadding(new Insets(15));

        for (Product p : products) {
            HBox row = new HBox(10);
            Label name = new Label(p.getName() + " - ₹" + p.getPrice());
            Button addBtn = new Button("Add to Cart");
            addBtn.setOnAction(e -> cart.addProduct(p));
            row.getChildren().addAll(name, addBtn);
            productLayout.getChildren().add(row);
        }

        Button viewCartBtn = new Button("View Cart");
        viewCartBtn.setOnAction(e -> showCartWindow());

        productLayout.getChildren().add(viewCartBtn);

        Scene scene = new Scene(productLayout, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showCartWindow() {
        Stage cartStage = new Stage();
        cartStage.setTitle("🛒 Your Cart");

        VBox cartLayout = new VBox(10);
        cartLayout.setPadding(new Insets(15));

        for (Product p : cart.getItems()) {
            cartLayout.getChildren().add(new Label(p.toString()));
        }

        Label total = new Label("Total: ₹" + cart.getTotal());
        cartLayout.getChildren().add(total);

        Scene scene = new Scene(cartLayout, 300, 250);
        cartStage.setScene(scene);
        cartStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
