package edu.utsa.cs3443.easyconnect.controller;
import edu.utsa.cs3443.easyconnect.model.DataHandler;
import edu.utsa.cs3443.easyconnect.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * This controller facilitates all login attempts.
 * It verifies valid input has been given before logging in. It then transfers the user to the next appropriate screen
 */
public class LoginController {
    private final Session session = Session.getInstance();
    private final DataHandler dataHandler = Session.getDataHandler();
    private final SceneManager sceneManager = SceneManager.getInstance();

    private String role;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private Hyperlink createAccount;
    @FXML private TextField emailField;

    /**
     * Sets the login for either doctors or patients
     *
     * @param role either {@code doctor} or {@code patient}
     */
    public void setRole(String role){
        this.role = role;
    }

    /**
     * When the login button is clicked.
     * Verifies given fields before allowing login.
     */
    @FXML
    private void onLogin(){
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        if(email.isEmpty() || password.isEmpty()){
            errorLabel.setText("Please enter your email and password.");
            return;
        }

        User user = dataHandler.findUsers(email, password);
        boolean found = user != null;
        if(!found){
            errorLabel.setText("Invalid email or password.");
            passwordField.clear();
            return;
        }
        session.setCurrentUser(user);
        sceneManager.buildShell();

    }

    /**
     * When the back button is clicked. Transfers the user back to the role selection screen.
     */
    @FXML
    private void onBack(){
        sceneManager.showRoleSelection();
    }

    /**
     * When the create account button is clicked. Transfers the user to the account creation screen.
     */
    @FXML
    private void onCreateAccount(){
        sceneManager.showOtherScreen("createAccount.fxml");
    }


}
