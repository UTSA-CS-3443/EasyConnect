package edu.utsa.cs3443.easyconnect.model;

/**
 * Medications are prescribed to patients and have dosages, frequencies, and correspond
 * to a specific patient and doctor.
 */
public class Medication implements toCSV{

    String name;
    String dosage;
    int frequency;
    private String patientID;
    private String doctorID;

    /**
     * Creates a new medication object using given parameters
     *
     * @param patientID
     * @param doctorID
     * @param n
     * @param d
     * @param f
     */
    public Medication(String patientID, String doctorID, String n, String d, int f) {
        this.patientID = patientID;
        this.doctorID = doctorID;
        name = n;
        dosage = d;
        frequency = f;
    }

    /**
     * Returns the name of the medication
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the dosage of the medication
     *
     * @return the dosage
     */
    public String getDosage() {
        return dosage;
    }

    /**
     * Returns the frequency of the medication
     *
     * @return the frequency
     */
    public int getFrequency() {
        return frequency;
    }

    /**
     * Sets the name of the medication
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the dosage of the medication
     *
     * @param dosage the new dosage
     */
    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    /**
     * Sets the frequency of the medication
     *
     * @param frequency the new frequency
     */
    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    /**
     * Returns the patient ID of the medication
     *
     * @return the patient ID
     */
    public String getPatientID(){
        return patientID;
    }

    /**
     * Returns the doctor ID of the medication
     *
     * @return the doctor ID
     */
    public String getDoctorID() {
        return doctorID;
    }

    /**
     * Sets the patient ID of the medication
     *
     * @param id the new patient ID
     */
    public void setPatientID(String id){
        this.patientID = id;
    }

    /**
     * Sets the doctor ID of the medication
     *
     * @param id the new doctor ID
     */
    public void setDoctorID(String id) {
        this.doctorID = id;
    }

    /**
     * Formats the medication in CSV. Returns it as a string
     *
     * @return a CSV-formatted string
     */
    public String toCSV() {
        return String.format("%s,%s,%s,%s,%d", patientID, doctorID, name, dosage, frequency);
    }

    /**
     * Return the medication's data as a string
     *
     * @return a string of data
     */
    @Override
    public String toString() {
        return "" + getName() + ", " + getDosage() + ", " + getFrequency();
    }
}
