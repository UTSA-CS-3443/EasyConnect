package edu.utsa.cs3443.easyconnect.model;

/**
 * Payments are balances that patients need to pay by a certain deadline
 */
public class Payment implements toCSV{

    private double amount;
    private String date;
    private String patientId;

    /**
     * Creates a new payment object using given parameters
     *
     * @param patientId
     * @param amount
     * @param date
     */
    public Payment(String patientId, double amount, String date) {
        this.patientId = patientId;
        this.amount = amount;
        this.date = date;
    }

    /**
     * Returns the balance owed for the payment
     *
     * @return a double amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the patient id associated with the payment
     *
     * @return a patient ID
     */
    public String getPatientId() {
        return patientId;
    }

    /**
     * Returns the date the payment is due
     *
     * @return the due date
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the amount the payment is for
     *
     * @param amount a double amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Sets the patient ID associated with this payment
     *
     * @param id the new ID
     */
    public void setPatientId(String id) {
        this.patientId = id;
    }

    /**
     * Sets the date the payment is due
     *
     * @param date the new date
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Returns a CS-formatted string representing the payment info
     *
     * @return a CSV-formatted string
     */
    @Override
    public String toCSV() {
        return String.format("%s,%.2f,%s", patientId, amount, date);
    }
}
