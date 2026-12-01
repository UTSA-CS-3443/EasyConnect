package edu.utsa.cs3443.easyconnect.controller;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.Map;
import java.util.HashMap;

/**
 * Controls the navigation menu on the sidebar.
 */
public class sideBarController {

    private final ToggleGroup toggleGroup = new ToggleGroup();
    @FXML private VBox menu;
    private final Map<String, ToggleButton> sideItems = new HashMap<>();
    private final SceneManager scenes = SceneManager.getInstance();
    private final Session session = Session.getInstance();

    /**
     * Initializes the scene manager
     */
    @FXML
    private void initialize() {
        SceneManager.getInstance().setSideMenu(this);
    }

    /**
     * Creates a button for navigation. Connects it to a specific screen and adds it to the menu.
     *
     * @param name the name of the button
     * @param fxml the screen it connects to.
     */
    private void addItem(String name, String fxml){
        ToggleButton button = new ToggleButton(name);
        button.getStyleClass().add("sidebar-item");
        button.setToggleGroup(toggleGroup);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setGraphicTextGap(10);
        button.setGraphic(dotSelection());

        button.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue) {
                button.getStyleClass().add("sidebar-item-selected");
                button.setGraphic(null);

            }
            else {
                button.getStyleClass().remove("sidebar-item-selected");
                button.setGraphic(dotSelection());
            }
        });


        button.setOnAction(e -> {
            if(button.isSelected()) {
                scenes.navigateScreen(fxml);
            }
            else{
                button.setSelected(true);
            }
        });
        sideItems.put(fxml, button);
        menu.getChildren().add(button);
    }

    /**
     * Creates a small dot to visualize selection
     *
     * @return returns a circle object.
     */
    private Circle dotSelection(){
        return new Circle(3, Color.web("#6C71E0"));
    }

    /**
     * Selects a button and shows it pressed down.
     *
     * @param fxml the screen to navigate t
     */
    public void selectItem(String fxml){
        ToggleButton button = sideItems.get(fxml);
        if(button != null) {
            button.setSelected(true);
        }
    }

    /**
     * Creates the menu with all of the initialized buttons and logo
     */
    public void createMenu() {
        menu.getChildren().clear();
        sideItems.clear();

        if (session.isDoctor()) {
            addItem("Dashboard", "doctorDashboard.fxml");
            addItem("Patient Lookup", "doctorLookup.fxml");
            addItem("Appointments", "appointments.fxml");
            addItem("Prescriptions", "doctorPrescription.fxml");
            addItem("Write Notes", "doctorNote.fxml");
            addItem("Account", "account.fxml");

        } else {
            addItem("Dashboard", "patientDashboard.fxml");
            addItem("Patient Form", "patientForm.fxml");
            addItem("Appointments", "appointments.fxml");
            addItem("Billing", "billing.fxml");
            addItem("Medications", "patientMedications.fxml");
            addItem("Doctor's Notes", "patientRecomendations.fxml");
            addItem("Account", "account.fxml");
        }
        ((ToggleButton) menu.getChildren().get(0)).fire();
    }

    /**
     * Logs out the current user and navigates back to the role selection screen.
     */
    @FXML
    private void onLogout(){
        Session.getInstance().logout();
        SceneManager.getInstance().showRoleSelection();
    }
}
