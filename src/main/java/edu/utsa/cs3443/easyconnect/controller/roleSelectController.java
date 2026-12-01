package edu.utsa.cs3443.easyconnect.controller;
import javafx.fxml.FXML;

/**
 * Allows the current user to navigate to the patient login or doctor login screens.
 */
public class roleSelectController {

    private final SceneManager scenes = SceneManager.getInstance();

    /**
     * Patient login screen
     */
    @FXML
    private void patientLogin(){
        scenes.showLogin("patient");
    }

    /**
     * Doctor login screen
     */
    @FXML
    private void doctorLogin(){
        scenes.showLogin("doctor");
    }

}
