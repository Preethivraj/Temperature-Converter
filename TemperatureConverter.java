package com.preethivraj.temperatureconverter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TemperatureConverter extends Application {

    private final TextField temperatureField = new TextField();
    private final ComboBox<String> conversionBox = new ComboBox<>();
    private final Label resultLabel = new Label();
    private final Label statusLabel = new Label();

    @Override
    public void start(Stage stage) {

        Label title = new Label("🌡 Smart Temperature Converter");
        title.setFont(Font.font(26));

        temperatureField.setPromptText("Enter Temperature");

        conversionBox.getItems().addAll(
                "Celsius → Fahrenheit",
                "Fahrenheit → Celsius",
                "Celsius → Kelvin",
                "Kelvin → Celsius"
        );

        conversionBox.getSelectionModel().selectFirst();

        Button convertBtn = new Button("Convert");
        Button resetBtn = new Button("Reset");

        convertBtn.setMaxWidth(Double.MAX_VALUE);
        resetBtn.setMaxWidth(Double.MAX_VALUE);

        convertBtn.setOnAction(e -> convertTemperature());

        resetBtn.setOnAction(e -> {
            temperatureField.clear();
            resultLabel.setText("");
            statusLabel.setText("");
            conversionBox.getSelectionModel().selectFirst();
        });

        resultLabel.setFont(Font.font(20));

        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        root.getChildren().addAll(
                title,
                temperatureField,
                conversionBox,
                convertBtn,
                resetBtn,
                resultLabel,
                statusLabel
        );

        Scene scene = new Scene(root, 500, 450);

        stage.setTitle("Temperature Converter");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void convertTemperature() {

        try {

            double value =
                    Double.parseDouble(
                            temperatureField.getText());

            String conversion =
                    conversionBox.getValue();

            double result;
            String unit;

            switch (conversion) {

                case "Celsius → Fahrenheit":
                    result = (value * 9 / 5) + 32;
                    unit = "°F";
                    break;

                case "Fahrenheit → Celsius":
                    result = (value - 32) * 5 / 9;
                    unit = "°C";
                    break;

                case "Celsius → Kelvin":
                    result = value + 273.15;
                    unit = "K";
                    break;

                case "Kelvin → Celsius":
                    result = value - 273.15;
                    unit = "°C";
                    break;

                default:
                    return;
            }

            resultLabel.setText(
                    String.format("Result: %.2f %s",
                            result,
                            unit)
            );

            double celsius =
                    conversion.startsWith("Celsius")
                            ? value
                            : result;

            if (celsius < 0) {
                statusLabel.setText("❄ Freezing Weather");
            } else if (celsius <= 35) {
                statusLabel.setText("☀ Pleasant Weather");
            } else {
                statusLabel.setText("🔥 Very Hot Weather");
            }

        } catch (NumberFormatException e) {

            Alert alert = new Alert(
                    Alert.AlertType.ERROR);

            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);

            alert.setContentText(
                    "Please enter a valid number."
            );

            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}