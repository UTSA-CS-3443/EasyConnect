package edu.utsa.cs3443.easyconnect.controller;
import edu.utsa.cs3443.easyconnect.model.Doctor;
import edu.utsa.cs3443.easyconnect.model.User;
import edu.utsa.cs3443.easyconnect.model.Patient;
import edu.utsa.cs3443.easyconnect.model.DataHandler;

/**
 * Stores information related to the current logged-in user's session.
 */
public class Session {
    private static Session instance;
    private User currentUser;

    private static DataHandler dataHandler;

    /**
     * Returns a static instance of this session that can be passed through different screens.
     *
     * @return the current session object.
     */
    public static Session getInstance(){
        if(instance == null){
            instance = new Session();
        }
        return instance;
    }

    /**
     * Returns a static instance of this session's DataHandler object to be passed through different screens.
     *
     * @return the current session DataHandler
     */
    public static DataHandler getDataHandler(){
        if(dataHandler == null){
            dataHandler = new DataHandler();
        }
        return dataHandler;
    }

    /**
     * Returns the current logged-in user.
     *
     * @return a User object
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Sets the current logged-in user.
     *
     * @param currentUser the new user.
     */
    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    /**
     * Logs out the current user.
     */
    public void logout(){
        currentUser = null;
    }

    /**
     * Checks if there is a user currently logged in.
     *
     * @return {@code true} if a user is logged-in, and {@code false} if not.
     */
    public boolean isLoggedIn(){
        return currentUser != null;
    }

    /**
     * Checks if the current user is a doctor.
     *
     * @return {@code true} if they are, and {@code false} if not.
     */
    public boolean isDoctor(){
        return currentUser instanceof Doctor;
    }

    /**
     * Checks if the current user is a patient.
     *
     * @return {@code true} if they are, and {@code false} if not.
     */
    public boolean isPatient(){
        return currentUser instanceof Patient;
    }
}
