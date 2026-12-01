package edu.utsa.cs3443.easyconnect.controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import edu.utsa.cs3443.easyconnect.model.Note;
import edu.utsa.cs3443.easyconnect.model.Patient;
import java.util.ArrayList;

/**
 * Shows the patient all of their current notes from doctors.
 */
public class PatientRecomendationController {

    @FXML private VBox recommendationList;

    /**
     * Initializes the text in the notes.
     */
    @FXML
    public void initialize() {
        Session session = Session.getInstance();
        Patient patient = (Patient) session.getCurrentUser();
        ArrayList<Note> notes = patient.getNotes();

        if (notes != null && !notes.isEmpty()) {
            for (Note note : notes) {
                recommendationList.getChildren().add(createLabel(note.getNote()));
            }
        } else {
            Label statusLabel = new Label("No recommendations found.");
            statusLabel.getStyleClass().add("component-Text");
            recommendationList.getChildren().add(statusLabel);
        }

    }

    /**
     * Creates a row for the note to be displayed.
     *
     * @param text the text to be shown.
     * @return the label to be shown.
     */
    private Label createLabel(String text){
        Label label = new Label("• "+ text);
        label.setWrapText(true);
        label.getStyleClass().add("component-Text");
        return label;
    }

}
