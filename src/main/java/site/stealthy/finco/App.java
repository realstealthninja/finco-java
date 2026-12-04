package site.stealthy.finco;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;


public class App extends Application {
    private static Scene scene;
    private final Logger logger = LoggerFactory.getLogger(App.class);


    @Override
    public void start(Stage stage) throws IOException {
    	logger.trace("Starting up");
        scene = new Scene(loadFXML("pages/Dashboard"), 640, 480);
        stage.setTitle("Finco");
        stage.setScene(scene);
        stage.show();
        logger.info("Application started");
    }
    
    @Override
    public void stop() {
    	logger.trace("Shutting down application");
    	DataSource db = DataSource.getInstance();
    	db.close();
    	logger.info("Application shutdown!");
    }

    /**
     * Sets the root scene to be a given FXML file
     * @param fxml the name of the FXML file to be set as root
     * @throws IOException
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Loads a given FXML file from it's filename
     * @param fxml the name of the FXML file
     * @return Parent the root of the FXML file
     * @throws IOException
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("ui/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Entry point of the java program
     * @param args arguments passed from the command line
     */
    public static void main(String[] args) {
        launch();
    }

}