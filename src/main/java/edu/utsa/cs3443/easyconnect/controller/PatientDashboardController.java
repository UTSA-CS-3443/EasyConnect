package edu.utsa.cs3443.easyconnect.controller;
import edu.utsa.cs3443.easyconnect.model.Medication;
import edu.utsa.cs3443.easyconnect.model.Patient;
import edu.utsa.cs3443.easyconnect.model.Appointment;
import edu.utsa.cs3443.easyconnect.model.Payment;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import java.time.LocalDate;

/**
 * The main screen of the patient. Displays relevant information and allows for quick actions.
 */
public class PatientDashboardController {
    private final SceneManager sceneManager = SceneManager.getInstance();
    @FXML private Label appointmentsLabel;
    @FXML private Label medicationsLabel;
    @FXML private Label paymentDueLabel;
    @FXML private Label paymentAmountLabel;

    private Session session;

    /**
     * Updates the quick action info for the current patient.
     */
    @FXML
    public void initialize(){
        session = Session.getInstance();
        showQuickActions();
    }

    /**
     * Quick action for letting patients fill out a form.
     */
    @FXML
    public void onFillOutForm(){
        sceneManager.navigateScreen("patientForm.fxml");
    }

    /**
     * Quick action for scheduling appointments.
     */
    @FXML
    public void onScheduleAppointment(){
        sceneManager.navigateScreen("appointments.fxml");
    }

    /**
     * Fills out the info on the quick action boxes.
     * Shows the next appointment, outstanding balance, and current medications.
     */
    private void showQuickActions() {
        Patient patient = (Patient) session.getCurrentUser();
        Appointment firstAppointment = patient.getFirstAppointment();

        if(firstAppointment != null){
            String date = firstAppointment.getDate();
            appointmentsLabel.setText(date);
        }
        else {
            appointmentsLabel.setText("No appointments");
        }

        Medication FirstMedication = patient.getFirstMedication();
        if(FirstMedication != null){
            String medicationName =  FirstMedication.getName() + "...";
            medicationsLabel.setText(medicationName);
        }
        else {
            medicationsLabel.setText("No medications");
        }

        Payment payment = patient.getPayment();
        if (payment == null || payment.getAmount() == 0) {
            paymentAmountLabel.setText("$0.00");
            paymentDueLabel.setText("No payment due");
            return;
        }
        else if(payment != null && payment.getAmount() > 0) {
            System.out.println("comparing");
            String date = payment.getDate();
            String today = LocalDate.now().toString();
            if(today.compareTo(date) <= 0) {
                String amount = "" + payment.getAmount();
                paymentAmountLabel.setText(amount);
                paymentDueLabel.setText(date);
            }
            else{
                String amount = "" + payment.getAmount();
                paymentAmountLabel.setText(amount);
                paymentDueLabel.setText("PAYMENT OVERDUE");
            }
        }
        else {
            System.out.println("no payments");
            paymentAmountLabel.setText("0.0");
            paymentDueLabel.setText("No Payments Due");
        }
    }
}
