package edu.utsa.cs3443.easyconnect.controller;

import edu.utsa.cs3443.easyconnect.model.DataHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import edu.utsa.cs3443.easyconnect.model.Patient;
import edu.utsa.cs3443.easyconnect.model.Payment;

import java.io.IOException;

/**
 * This screen allows patients to pay off their bill and clear their balance.
 * It shows upcoming payment dates and the balanced owed.
 */
public class PatientBillingController {
    @FXML private Label balanceDueLabel;
    @FXML private Label dueDateLabel;
    private double amount;
    private String date;
    private Patient patient;
    private Session session;

    /**
     * Initializes the payment info schown on the screen.
     */
    @FXML private void initialize() {
        session = Session.getInstance();
        patient = (Patient) session.getCurrentUser();
        showPayment();
    }

    /**
     * Allows the patient to pay off their balance.
     * Updates the info shown to reflect.
     */
    @FXML private void makePayment(){
        Payment payment = patient.getPayment();
        if(payment == null){
            return;
        }
        payment.setAmount(0.0);
        showPayment();

        try {
            Session.getDataHandler().savePayments();
        } catch (IOException e) {
            System.out.printf("Error saving: %s\n", e.getMessage());
        }
    }

    /**
     * Updates the info shown on the screen. Reflects the current user's outstanding balance and payment due date.
     */
    private void showPayment() {
        Payment payment = patient.getPayment();
        if (payment == null || payment.getAmount() == 0) {
            balanceDueLabel.setText("$0.00");
            dueDateLabel.setText("No payment due");
            return;
        }
        balanceDueLabel.setText(String.format("%.2f", payment.getAmount()));
        dueDateLabel.setText(payment.getDate());
    }
}
