package edu.utsa.cs3443.easyconnect.model;

import java.util.ArrayList;

/**
 * Doctors are users with elevated permissions to interact with other patients and edit info.
 */
public class Doctor extends User implements toCSV {

    private ArrayList<Appointment> appointments;
    private ArrayList<String> patients;
    private ArrayList<Note> notes;

    /**
     * Creates a new doctor given user and doctor data.
     *
     * @param id
     * @param name
     * @param password
     * @param email
     * @param address
     * @param gender
     * @param dateOfBirth
     * @param phoneNumber
     * @param appointments
     * @param notes
     */
    public Doctor(String id, String name, String password, String email, String address, String gender,
                  String dateOfBirth, String phoneNumber, ArrayList<Appointment> appointments, ArrayList<Note> notes) {
        super(id, name, password, email, address, gender, dateOfBirth, phoneNumber);

        this.appointments = appointments;
        this.patients = new ArrayList<>();
        this.notes = notes;
    }

    /**
     * Returns the doctor's appointments
     *
     * @return An ArrayList of Appointment objects
     */
    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    /**
     * Sets the doctor's appointments to another list
     *
     * @param appointments the new list of appointment objects
     */
    public void setAppointments(ArrayList<Appointment> appointments) {
        this.appointments = appointments;
    }

    /**
     * Prescribes a medication for a patient
     *
     * @param patient the patient object
     * @param medication the medication object
     */
    public void prescribeMedication(Patient patient, Medication medication) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient is required");
        }
        if (medication == null) {
            throw new IllegalArgumentException("Medication is required");
        }

        patient.getMedications().add(medication);
    }

    /**
     * Writes a note for a patient
     *
     * @param patient the patient object
     * @param n the note being issued
     */
    public void writeNote(Patient patient, String n) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient is required");
        }

        if (n == null || n.trim().isEmpty()) {
            throw new IllegalArgumentException("Note cannot be empty");
        }

        Note note = new Note(patient.getId(), getId(), n);
        patient.getNotes().add(note);
    }

    /**
     * Returns the doctor as a CSV-formatted string
     *
     * @return A CSV-formatted string
     */
    @Override
    public String toCSV() {
        return getId() + ",doctor," + getName() + "," + getPassword() + "," + getEmail() + "," + getAddress() + "," + getGender() + "," + getDateOfBirth() + "," + getPhoneNumber() + ",0";
    }
}
