/**
 * Author: Zachary Gunn
 * Project: Trip Cost Estimator
 * Date: February 2026
 * Description: JavaFX GUI for collecting trip information, converting units,
 *              and displaying the total trip cost.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TripCostEstimator extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Main layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        // Input fields
        TextField tfDistance = new TextField();
        TextField tfGasPrice = new TextField();
        TextField tfGasMileage = new TextField();
        TextField tfHotel = new TextField();
        TextField tfFood = new TextField();
        TextField tfDays = new TextField();
        TextField tfAttractions = new TextField();

        // ComboBoxes
        ComboBox<String> cbDistance = new ComboBox<>();
        cbDistance.getItems().addAll("Miles", "Kilometers");
        cbDistance.setValue("Miles");

        ComboBox<String> cbGasPrice = new ComboBox<>();
        cbGasPrice.getItems().addAll("Dollars/Gallon", "Dollars/Liter");
        cbGasPrice.setValue("Dollars/Gallon");

        ComboBox<String> cbGasMileage = new ComboBox<>();
        cbGasMileage.getItems().addAll("MPG", "KM/L");
        cbGasMileage.setValue("MPG");

        // Output field (non-editable)
        TextField tfOutput = new TextField();
        tfOutput.setEditable(false);

        // Calculate button
        Button btCalculate = new Button("Calculate");

        // Calculate button handler
        btCalculate.setOnAction(e -> {
            try {
                // Read numeric inputs
                double distance = Double.parseDouble(tfDistance.getText());
                double gasPrice = Double.parseDouble(tfGasPrice.getText());
                double gasMileage = Double.parseDouble(tfGasMileage.getText());
                double hotel = Double.parseDouble(tfHotel.getText());
                double food = Double.parseDouble(tfFood.getText());
                int days = Integer.parseInt(tfDays.getText());
                double attractions = Double.parseDouble(tfAttractions.getText());

                // Convert distance to miles if needed
                if (cbDistance.getValue().equals("Kilometers")) {
                    distance = distance / TripCost.KILOMETERS_PER_MILE;
                }

                // Convert gas price to dollars per gallon if needed
                if (cbGasPrice.getValue().equals("Dollars/Liter")) {
                    gasPrice = gasPrice * TripCost.LITERS_PER_GALLON;
                }

                // Convert gas mileage to MPG if needed
                if (cbGasMileage.getValue().equals("KM/L")) {
                    gasMileage = gasMileage * TripCost.KM_PER_LITER_TO_MPG;
                }

                // Create TripCost object with normalized values
                TripCost trip = new TripCost(
                        distance,
                        gasMileage,
                        gasPrice,
                        hotel,
                        food,
                        days,
                        attractions
                );

                // Compute total cost
                double total = trip.getTotalCost();

                // Display formatted result
                tfOutput.setText(String.format("$%.2f", total));

            } catch (NumberFormatException ex) {
                tfOutput.setText("Invalid input");
            }
        });

        // Layout positions
        grid.add(new Label("Distance:"), 0, 0);
        grid.add(tfDistance, 1, 0);
        grid.add(cbDistance, 2, 0);

        grid.add(new Label("Gas Price:"), 0, 1);
        grid.add(tfGasPrice, 1, 1);
        grid.add(cbGasPrice, 2, 1);

        grid.add(new Label("Gas Mileage:"), 0, 2);
        grid.add(tfGasMileage, 1, 2);
        grid.add(cbGasMileage, 2, 2);

        grid.add(new Label("Hotel Cost per Day:"), 0, 3);
        grid.add(tfHotel, 1, 3);

        grid.add(new Label("Food Cost per Day:"), 0, 4);
        grid.add(tfFood, 1, 4);

        grid.add(new Label("Number of Days:"), 0, 5);
        grid.add(tfDays, 1, 5);

        grid.add(new Label("Attractions Cost:"), 0, 6);
        grid.add(tfAttractions, 1, 6);

        grid.add(btCalculate, 1, 7);

        grid.add(new Label("Total Trip Cost:"), 0, 8);
        grid.add(tfOutput, 1, 8);

        // Scene setup
        Scene scene = new Scene(grid, 480, 420);
        primaryStage.setTitle("Trip Cost Estimator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}