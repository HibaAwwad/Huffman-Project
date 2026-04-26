package com.example.algo2project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

class MainScreen {
    private Stage compressionStage;

    private StackPane root;
    private Stage primaryStage;
    private Text welcomeText, description;
    private Button startButton;

    public MainScreen(Stage primaryStage) {
        this.primaryStage = primaryStage;
        root = new StackPane();
        root.setStyle("-fx-background-color: #F2D1C8;");

        // VBox for central content
        VBox contentBox = new VBox();
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setSpacing(30);
        contentBox.setPadding(new Insets(40));

        // Image at top-left corner using AnchorPane
        AnchorPane imageAnchorPane = new AnchorPane();
        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream("/img1.png")));
        imageView.setFitWidth(200);
        imageView.setFitHeight(200);
        AnchorPane.setTopAnchor(imageView, 10.0);  // small margin from top
        AnchorPane.setLeftAnchor(imageView, 10.0); // small margin from left
        imageAnchorPane.getChildren().add(imageView);
        imageAnchorPane.setPickOnBounds(false); // allow clicks to pass through

        // Welcome Text
        welcomeText = new Text("Welcome to Encode And Decode Files Program");
        welcomeText.setStyle("-fx-font-size: 36; -fx-fill: #333333;");
        try {
            welcomeText.setFont(Font.loadFont(getClass().getResourceAsStream("/casual.ttf"), 36));
        } catch (Exception e) {
            System.out.println("Custom font not found, using default");
        }

        // Description Text
        description = new Text("This program provides an efficient solution for compressing and decompressing files using the Huffman coding algorithm.\n" +
                " It analyzes your input file to build an optimal prefix code, assigning shorter codes to more frequent bytes and longer codes to less frequent ones,\n" +
                " significantly reducing file size without data loss."
        );
        description.setStyle("-fx-font-size: 18; -fx-fill: #555555;");
        description.setTextAlignment(TextAlignment.CENTER);

        // Start Button
        startButton = new Button("Get Started");
        startButton.setStyle("-fx-font-size: 18; " + "-fx-background-color: #A67F6F; " + "-fx-text-fill: white; " + "-fx-padding: 10 20; " + "-fx-background-radius: 5;");
        startButton.setOnAction(e -> {
            try {
                Stage compressionStage = new Stage();
                compressionStage.setTitle("Huffman Compression Tool");

                Main mainApp = new Main();
                mainApp.start(compressionStage);

                primaryStage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        contentBox.getChildren().addAll(welcomeText, description, startButton);

        // Add both to root StackPane
        root.getChildren().addAll(contentBox, imageAnchorPane);
        StackPane.setAlignment(imageAnchorPane, Pos.TOP_LEFT);
    }

    public StackPane getRoot() {
        return root;
    }
}
