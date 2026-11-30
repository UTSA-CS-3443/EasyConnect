package edu.utsa.cs3443.easyconnect.model;

/**
 * Notes are messages/recommendations from a doctor to a patient
 */
public class Note implements toCSV{

    private String note;
    private String patientId;
    private String doctorId;

    /**
     * Creates a new note using given parameters
     *
     * @param patientId
     * @param doctorId
     * @param note
     */
    public Note(String patientId, String doctorId, String note) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.note = note;
    }

    /**
     * Returns the content of the note
     *
     * @return a string containing the message
     */
    public String getNote() {
        return note;
    }

    /**
     * Returns the patient ID associated with this note
     *
     * @return the patient ID
     */
    public String getPatientId() {
        return patientId;
    }

    /**
     * Returns the doctor ID associated with this note
     *
     * @return the doctor ID
     */
    public String getDoctorId() {
        return doctorId;
    }

    /**
     * Sets the message of the note
     *
     * @param note the new message
     */
    public void setNote(String note) {
        this.note = note;
    }

    /**
     * Sets the patient ID of the note
     *
     * @param id the new patient ID
     */
    public void setPatientId(String id) {
        this.patientId = id;
    }

    /**
     * Sets the doctor ID of the note
     *
     * @param id the new doctor ID
     */
    public void setDoctorId(String id) {
        this.doctorId = id;
    }

    /**
     * Returns the note's data as a string in CSV format
     *
     * @return a CSV-formatted string
     */
    @Override
    public String toCSV() {
        return String.format("%s,%s,%s", patientId, doctorId, note);
    }
}
