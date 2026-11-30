package edu.utsa.cs3443.easyconnect.model;

import edu.utsa.cs3443.easyconnect.controller.SceneManager;
import edu.utsa.cs3443.easyconnect.controller.Session;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * The main application for running EasyConnect
 */
public class EasyConnectApp extends Application {

    /**
     * Starts the application. Initializes into the role selection window.
     *
     * @param stage the main window
     */
    @Override
    public void start(Stage stage) {
        DataHandler dataHandler = Session.getDataHandler();
        dataHandler.loadPatients();
        dataHandler.loadDoctors();
        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.intialize(stage);
        stage.setTitle("EasyConnect");
        sceneManager.showRoleSelection();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
