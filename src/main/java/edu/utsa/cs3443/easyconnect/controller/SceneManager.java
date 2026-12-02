package edu.utsa.cs3443.easyconnect.controller;

import java.io.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class SceneManager {
    private Stage stage;
    private BorderPane shell;
    private SideBarController sideMenu;
    private static SceneManager instance;
    private static final String FXML_PATH = "/edu/utsa/cs3443/easyconnect/layouts/";

    /**
     * Returns the static instance of this scene manager to be passed through different screens
     *
     * @return the SceneManager object
     */
    public static SceneManager getInstance() {
        if (instance == null) {
            instance = new SceneManager();
        }
        return instance;
    }

    /**
     * Loads an fxml file
     *
     * @param loader an FXMLLoader object
     * @return the loaded file
     * @param <T> generic
     */
    private <T> T loadFile(FXMLLoader loader) {
        try{
            return loader.load();
        }
        catch(IOException e){
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Loads another screen to be shown in the main window.
     *
     * @param fxml the fxml string to the new screen
     */
    public void showOtherScreen(String fxml){
        Parent root = loadFile(new FXMLLoader(getClass().getResource(FXML_PATH+fxml)));
        stage.setScene(newScene(root));
    }

    /**
     * Navigates to the role selection screen.
     */
    public void showRoleSelection(){
        showOtherScreen("RoleSelect.fxml");
    }

    /**
     * Navigates to the login screen for patients and doctors respectively
     *
     * @param role either {@code patient} or {@code doctor}
     */
    public void showLogin(String role){
        String fxml = role.equals("doctor") ? "doctorLogin.fxml" : "patientLogin.fxml";
        FXMLLoader loader = new FXMLLoader(getClass().getResource(FXML_PATH+fxml));
        Parent root = loadFile(loader);
        LoginController lC = loader.getController();
        lC.setRole(role);
        stage.setScene(newScene(root));

    }

    /**
     * Initialize the stage
     *
     * @param stage the stage
     */
    public void intialize(Stage stage) {
        this.stage = stage;
    }

    /**
     * Creates the sidebar with space for the main window
     */
    public void buildShell(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource(FXML_PATH+"main.fxml"));
        shell = loadFile(loader);
        sideMenu.createMenu();
        stage.setScene(newScene(shell));
    }

    /**
     * Shows the given fxml file in the main window section.
     *
     * @param fxml the screen to load
     */
    public void showMainScreen(String fxml){
        Parent mainScreen = loadFile(new FXMLLoader(getClass().getResource(FXML_PATH+fxml)));
        shell.setCenter(mainScreen);
    }

    /**
     * Navigates to a new screen in the main window
     *
     * @param fxml the new screen
     */
    public void navigateScreen(String fxml){
        sideMenu.selectItem(fxml);
        showMainScreen(fxml);
    }

    /**
     * Sets the CSS Styling of the new scene and loads it.
     *
     * @param root
     * @return the new scene
     */
    private Scene newScene(Parent root){
        Scene scene  = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/edu/utsa/cs3443/easyconnect/stylesheets/styles.css").toExternalForm());
        return scene;
    }

    /**
     * Initialize the sideBarController
     *
     * @param s the sideBarController object
     */
    public void setSideMenu(SideBarController s) {
        this.sideMenu = s;
    }
}
