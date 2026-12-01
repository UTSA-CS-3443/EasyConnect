package edu.utsa.cs3443.easyconnect.controller;

import edu.utsa.cs3443.easyconnect.model.DataHandler;
import edu.utsa.cs3443.easyconnect.model.Doctor;
import edu.utsa.cs3443.easyconnect.model.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * This screen allows doctors to write notes for patients.
 * They specify the patient ID and provide the body of the note.
 */
public class DoctorNoteController {
    @FXML private TextField patientField;
    @FXML private TextField doctorIdField;
    @FXML private TextArea recommendationArea;
    @FXML private Button saveNoteButton;
    @FXML private Label statusLabel;

    private final Session session = Session.getInstance();
    private final DataHandler dataHandler = Session.getDataHandler();

    /**
     * Initializes the doctor ID section and locks the user out if they are not a doctor
     */
    @FXML
    public void initialize() {
        saveNoteButton.setDisable(!session.isDoctor());

        if (session.isDoctor()) {
            doctorIdField.setText(session.getCurrentUser().getId());
        } else {
            statusLabel.setText("Please log in as a doctor");
        }
    }

    /**
     * Saves the note when valid parameters are given
     *
     * @param event the event
     */
    @FXML
    private void onSavePatientNoteButtonClick(ActionEvent event) {
        if (!session.isDoctor()) {
            statusLabel.setText("Please log in as a doctor");
            return;
        }

        Patient patient = dataHandler.getPatient(patientField.getText().trim());
        if (patient == null) {
            statusLabel.setText("Enter an existing patient ID");
            return;
        }

        String note = recommendationArea.getText().trim();
        if (!validText(note)) {
            statusLabel.setText("Enter a note on one line without commas");
            return;
        }

        Doctor doctor = (Doctor) session.getCurrentUser();
        doctor.writeNote(patient, note);
        dataHandler.saveNotes();
        clearNoteFields();
        statusLabel.setText("Note saved for " + patient.getName());
    }

    /**
     * Verifies that note text does not include commas or newline characters
     *
     * @param text the text to be verified.
     * @return {@code true} if valid, {@code false} if not.
     */
    private boolean validText(String text) {
        return !text.isEmpty()
                && !text.contains(",")
                && !text.contains("\n")
                && !text.contains("\r");
    }

    /**
     * Clears the text area for the doctor.
     */
    private void clearNoteFields() {
        recommendationArea.clear();
    }
}
