package edu.utsa.cs3443.easyconnect.model;

/**
 * Appointments are meetings scheduled between a patient and a doctor. They have a date and time.
 */
public class Appointment implements toCSV {

    private String date;
    private String time;
    private String patientId;
    private String doctorID;

    /**
     * Creates a new appointment
     *
     * @param pId the patient ID
     * @param dId the doctor ID
     * @param d the date
     * @param t the time
     */
    public Appointment(String pId, String dId, String d, String t) {
        patientId = pId;
        doctorID = dId;
        date = d;
        time = t;
    }

    /**
     * Returns the date the appointment occurs
     * @return the date
     */
    public String getDate() {
        return date;
    }

    /**
     * Returns the time the appointment occurs
     * @return the time
     */
    public String getTime() {
        return time;
    }

    /**
     * Sets the date the appointment occurs
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Sets the time the appointment occurs
     */
    public void setTime(String time) {
        this.time = time;
    }

    /**
     * Returns the patient ID
     * @return the patient ID
     */
    public String getPatientId(){
        return patientId;
    }

    /**
     * Sets the patient ID
     * @param id the new patient ID
     */
    public void setPatientId(String id){
        patientId = id;
    }

    /**
     * Returns the doctor ID
     * @return the doctor ID
     */
    public String getDoctorID(){
        return doctorID;
    }

    /**
     * Sets the doctor ID
     * @param id the new doctor ID
     */
    public void setDoctorID(String id){
        doctorID = id;
    }

    /**
     * Returns a string representing this appointment. It is in a CSV format
     * @return a CSV-formatted string
     */
    public String toCSV() {
        return patientId + "," + doctorID + "," + date + "," + time;
    }
}
