package edu.utsa.cs3443.easyconnect.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Patients are regular users who can interact with only their information.
 * They can view their data and change certain attributes.
 */
public class Patient extends User implements toCSV {
    private ArrayList<Appointment> appointments;
    private MedicalRecord medicalRecord;
    private Payment payment;
    private ArrayList<Note> notes;
    private ArrayList<Medication> medications;

    /**
     * Creates a patient object using given parameters
     * @param id
     * @param n the name
     * @param p the password
     * @param e the email
     * @param a the address
     * @param g the gender
     * @param d the date of birth
     * @param pN the phone number
     * @param payment
     * @param appointments
     * @param medications
     * @param notes
     * @param record
     */
    public Patient(String id, String n, String p, String e, String a, String g, String d, String pN, Payment payment, ArrayList<Appointment> appointments, ArrayList<Medication> medications, ArrayList<Note> notes, MedicalRecord record) {
        super(id, n, p, e, a, g, d, pN);
        this.appointments = (appointments != null) ? appointments : new ArrayList<>();
        this.medications = (medications != null) ? medications : new ArrayList<>();
        this.medicalRecord = record;
        this.payment = payment;
        this.notes = (notes != null) ? notes : new ArrayList<>();

    }

    /**
     * Returns the patient's appointments
     *
     * @return a list of the patient's appointments
     */
    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    /**
     * Sets the patient's appointments to a new list
     *
     * @param appointments the new list
     */
    public void setAppointments(ArrayList<Appointment> appointments) {
        this.appointments = appointments;
    }

    /**
     * Returns the medical record of this patient
     *
     * @return the medical record object
     */
    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }

    /**
     * Sets the medical record of this patient to a new one
     *
     * @param medicalRecord the new medical record
     */
    public void setMedicalRecord(MedicalRecord medicalRecord) {
        this.medicalRecord = medicalRecord;
    }

    /**
     * Returns the patient's notes
     *
     * @return the notes of the patient
     */
    public ArrayList<Note> getNotes() {
        return notes;
    }

    /**
     * Sets the notes of the patient to a new list
     *
     * @param notes the new list of notes
     */
    public void setNotes(ArrayList<Note> notes) {
        this.notes = notes;
    }

    /**
     * Returns a list of the patient's medications
     *
     * @return a list of medications
     */
    public ArrayList<Medication> getMedications() {
        return medications;
    }

    /**
     * Sets the medications of the patient
     *
     * @param medications a new list of medications
     */
    public void setMedications(ArrayList<Medication> medications) {
        this.medications = medications;
    }

    /**
     * Returns the payment info for the patient
     *
     * @return a payment object
     */
    public Payment getPayment() {
        return payment;
    }

    /**
     * Set the payment for the payment to a new payment
     *
     * @param payment the new payment
     */
    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    /**
     * Returns the patient as a CSV-formatted string.
     *
     * @return the CSV-formatted string
     */
    public String toCSV(){
        //id,userType,name,password,email,address,gender,dateOfBirth,phoneNumber,balance
        double balance = (payment == null) ? 0.0 : payment.getAmount();
        return getId() + ",patient," + getName() + "," + getPassword() + "," + getEmail() + "," + getAddress() + "," + getGender() + "," + getDateOfBirth() + "," + getPhoneNumber() + "," + balance;
    }

    /**
     * Returns the first medication in the list of medications for the patient
     * @return
     */
    public Medication getFirstMedication(){
        if(medications == null || medications.isEmpty()){
            return null;
        }
        return medications.get(0);
    }

    /**
     * Returns the patient's next scheduled appointment. Defaults to the first one.
     *
     * @return an appointment object
     */
    public Appointment getFirstAppointment() {
        if(appointments == null || appointments.isEmpty()){
            return null;
        }

        appointments.sort(new Comparator<Appointment>() {
            @Override
            public int compare(Appointment o1, Appointment o2) {
                return o1.getDate().compareTo(o2.getDate());
            }
        });

        String date = LocalDate.now().toString();
        for(Appointment a: appointments) {
            if(date.compareTo(a.getDate()) <= 0)
                return appointments.get(0);
        }
        return appointments.get(0);
    }
}
