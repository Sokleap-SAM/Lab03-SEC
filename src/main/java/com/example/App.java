package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.URL; 

public class App extends Application {

    private static final Logger logger = LoggerFactory.getLogger(App.class);
    
    private static final String APPLICATION_TITLE = "Student Management System - MVC Demo";
    private static final String VERSION = "1.0.0";
    private static final int WINDOW_WIDTH = 1200;
    private static final int WINDOW_HEIGHT = 800;
    private static final int MIN_WINDOW_WIDTH = 1000;
    private static final int MIN_WINDOW_HEIGHT = 600;
    
    @Override
    public void start(Stage primaryStage) {
        try {
            logger.info("Starting Student Management Application v{}", VERSION);
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/StudentManagement.fxml"));
            Parent root = loader.load();

            javafx.geometry.Rectangle2D vb = javafx.stage.Screen.getPrimary().getVisualBounds();
            double winW = Math.min(WINDOW_WIDTH, vb.getWidth());
            double winH = Math.min(WINDOW_HEIGHT, vb.getHeight());

            Scene scene = new Scene(root, winW, winH);

            URL cssUrl = getClass().getResource("/css/light_theme.css"); 
            
            if (cssUrl != null) {
                String cssPath = cssUrl.toExternalForm();
                scene.getStylesheets().add(cssPath);
                logger.info("CSS stylesheet successfully loaded: {}", cssPath);
            } else {
                logger.warn("CSS stylesheet not found at path: /css/light_theme.css. Application will run unstyled.");
            }
            
            primaryStage.setTitle(APPLICATION_TITLE);
            primaryStage.setScene(scene);

            primaryStage.setMinWidth(Math.min(MIN_WINDOW_WIDTH, vb.getWidth()));
            primaryStage.setMinHeight(Math.min(MIN_WINDOW_HEIGHT, vb.getHeight()));

            primaryStage.setX(vb.getMinX() + (vb.getWidth() - winW) / 2);
            primaryStage.setY(vb.getMinY() + (vb.getHeight() - winH) / 2);     

            primaryStage.centerOnScreen();
            
            primaryStage.setOnCloseRequest(event -> {
                logger.info("Application shutdown requested via window close");
                handleApplicationShutdown();
            });
            
            primaryStage.show();
            
            logger.info("Student Management Application started successfully");
            
        } catch (Exception e) {
            logger.error("Failed to start application", e);
            showErrorAndExit("Startup Error", "Failed to start the application", e);
        }
    }

    @Override
    public void stop() throws Exception {
        logger.info("Application is stopping...");
        handleApplicationShutdown();
        super.stop();
    }
    
    private void handleApplicationShutdown() {
        try {
            logger.info("Application shutdown completed successfully");
        } catch (Exception e) {
            logger.error("Error during application shutdown", e);
        }
    }
    
    private void showErrorAndExit(String title, String header, Exception exception) {
        javafx.application.Platform.runLater(() -> {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText(header);
            alert.setContentText(exception.getMessage());
            
            alert.showAndWait();
            javafx.application.Platform.exit();
        });
    }
    
    public static void main(String[] args) {
        // Set application properties
        System.setProperty("app.name", "Student Management System");
        System.setProperty("app.version", VERSION);
        
        logger.info("Launching Student Management Application...");
        logger.info("Java Version: {}", System.getProperty("java.version"));
        logger.info("JavaFX Version: {}", System.getProperty("javafx.version"));
        logger.info("Operating System: {} {}", 
                        System.getProperty("os.name"), System.getProperty("os.version"));
        
        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            logger.error("Uncaught exception in thread {}: {}", thread.getName(), exception.getMessage(), exception);
        });
        
        try {
            launch(args);
        } catch (Exception e) {
            logger.error("Failed to launch application", e);
            System.exit(1);
        }
    }
}