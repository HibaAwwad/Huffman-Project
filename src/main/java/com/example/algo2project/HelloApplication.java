package com.example.algo2project;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HelloApplication extends Application {  //splash screen
    private VBox splashContent,splashRoot;
    private StackPane  mainContent;
    MainScreen mainScreen;
    private StackPane rootContainer;
    private ImageView imageView;
    @Override
    public void start(Stage primaryStage) {
        splashContent = createSplashContent();
        mainScreen= new MainScreen(primaryStage);
        mainContent= mainScreen.getRoot();
        mainContent.setOpacity(0);

        rootContainer = new StackPane();
        rootContainer.getChildren().addAll(splashContent, mainContent);

        Scene scene = new Scene(rootContainer, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Travelly");
        primaryStage.setFullScreen(true);
        primaryStage.show();

        playSplashAnimations(splashContent);

        new java.util.Timer().schedule(
                new java.util.TimerTask() {
                    @Override
                    public void run() {
                        Platform.runLater(() -> {
                            FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), splashContent);
                            fadeOut.setFromValue(1.0);
                            fadeOut.setToValue(0.0);

                            FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), mainContent);
                            fadeIn.setFromValue(0.0);
                            fadeIn.setToValue(1.0);

                            fadeOut.setOnFinished(e -> fadeIn.play());
                            fadeOut.play();
                        });
                    }
                },
                5000
        );
    }

    private VBox createSplashContent() {
        splashRoot = new VBox();
        splashRoot.setStyle("-fx-background-color: #F2D1C8;");
        splashRoot.setAlignment(Pos.CENTER);
        splashRoot.setSpacing(20);

        imageView = new ImageView(new Image(getClass().getResourceAsStream("/img1.png")));
        imageView.setFitWidth(500);
        imageView.setFitHeight(500);
        imageView.setPreserveRatio(true);

        Text text = new Text("Encode And Decode");
        text.setStyle("-fx-font-size: 80; -fx-font-weight: bold; -fx-fill: #333333;");
        try {
            text.setFont(Font.loadFont(getClass().getResourceAsStream("/casual.ttf"), 80));
        } catch (Exception e) {
            System.out.println("Custom font not found, using default");
        }

        VBox.setMargin(imageView, new Insets(0, 0, 50, 0));
        VBox.setMargin(text, new Insets(20, 0, 0, 0));
        splashRoot.getChildren().addAll(imageView, text);

        return splashRoot;
    }

    private void playSplashAnimations(VBox splashRoot) {
        ImageView imageView = (ImageView) splashRoot.getChildren().get(0);
        Text text = (Text) splashRoot.getChildren().get(1);

        // Image comes from top
        TranslateTransition imageTranslate = new TranslateTransition(Duration.seconds(2), imageView);
        imageTranslate.setFromY(-300);
        imageTranslate.setToY(0);

        FadeTransition imageFade = new FadeTransition(Duration.seconds(2), imageView);
        imageFade.setFromValue(0.0);
        imageFade.setToValue(1.0);

        // Text comes from bottom
        TranslateTransition textTranslate = new TranslateTransition(Duration.seconds(2), text);
        textTranslate.setFromY(300);
        textTranslate.setToY(0);

        FadeTransition textFade = new FadeTransition(Duration.seconds(2), text);
        textFade.setFromValue(0.0);
        textFade.setToValue(1.0);

        // Play all animations together
        new ParallelTransition(imageTranslate, imageFade, textTranslate, textFade).play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}