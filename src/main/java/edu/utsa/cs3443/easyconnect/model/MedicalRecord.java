package edu.utsa.cs3443.easyconnect.model;

import java.util.ArrayList;

/**
 * Represents a medical history, symptom list, and other data
 */
public class MedicalRecord implements toCSV {

    private ArrayList<String> symptoms;
    private ArrayList<Medication> medications;
    private ArrayList <String> medicalHistory;
    private String filePath;
    private String id;
    private String name;
    private String date;

    /**
     * Creates the medical record using given parameters
     *
     * @param id
     * @param name
     * @param dateOfBirth
     * @param f
     */
    public MedicalRecord(String id, String name, String dateOfBirth, String f) {
        this.id = id;
        this.name = name;
        this.date = dateOfBirth;
        this.medicalHistory = new ArrayList<>();
        filePath = f;
        symptoms = new ArrayList<>();
        medications = new ArrayList<>();
    }

    /**
     * Returns a list of the symptoms affecting a patient
     *
     * @return an ArrayList of symptoms
     */
    public ArrayList<String> getSymptoms() {
        return symptoms;
    }


    /**
     * Returns the id of the patient of this record
     *
     * @return the patient id
     */
    public String getId(){
        return id;
    }

    /**
     * Returns the name of the patient of this record
     *
     * @return the patient name
     */
    public String getName(){
        return name;
    }

    /**
     * Sets the name of the patient of this record
     *
     * @param name the new patient name
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Returns the date of birth of this record
     *
     * @return the date of birth
     */
    public String getDateOfBirth(){
        return date;
    }

    /**
     * Sets the date of birth for this record
     *
     * @param date the new date of birth
     */
    public void setDateOfBirth(String date){
        this.date = date;
    }

    /**
     * Sets the id of this record
     *
     * @param id the id
     */
    public void setId(String id){
        this.id = id;
    }

    /**
     * Sets the medications held by this record
     *
     * @return A list of medications
     */
    public ArrayList<Medication> getMedications() {
        return medications;
    }

    /**
     * Sets the symptoms in this record
     *
     * @param symptoms a new list of symptoms
     */
    public void setSymptoms(ArrayList<String> symptoms) {
        this.symptoms = symptoms;
    }

    /**
     * Sets the medications in this record
     *
     * @param medications a new list of medications
     */
    public void setMedications(ArrayList<Medication> medications) {
        this.medications = medications;
    }

    /**
     * Sets the medical history in this record
     *
     * @param medicalHistory the medical history
     */
    public void setMedicalHistory(ArrayList<String> medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    /**
     * Gets the medical history in this record
     *
     * @return a list of the medical history
     */
    public ArrayList<String> getMedicalHistory(){
        return medicalHistory;
    }

    /**
     * Adds a medication to this record
     *
     * @param medication the new medication
     */
    public void addMedication(Medication medication) {
        medications.add(medication);
    }

    /**
     * Gets a medication from the record
     *
     * @param name the name of the medication
     * @return the medication object
     */
    public Medication getMedication(String name) {
        for (Medication m: medications)
            if (m.getName().equals(name))
                return m;
        return null;
    }


    /**
     * Removes a medication from this record
     *
     * @param name the name of the medication
     * @return the medication if found. Null if not found.
     */
    public Medication removeMedication(String name) {
        for (int i = 0; i < medications.size(); i++) {
            Medication medication = medications.get(i);
            if(medication.getName().equals(name)) {
                medications.remove(i);
                return medication;
            }
        }
        return null;
    }

    /**
     * Adds a symptom to this record
     *
     * @param symptom the new symptom
     */
    public void addSymptom(String symptom) {
        symptoms.add(symptom);
    }

    /**
     * Removes a symptom from this record
     *
     * @param name the name of the symptom
     * @return returns the symptom if found. Null if not.
     */
    public String removeSymptom(String name) {
        for (int i = 0; i < symptoms.size(); i++) {
            String symptom = symptoms.get(i);
            if(symptom.equals(name)) {
                symptoms.remove(i);
                return symptom;
            }
        }
        return null;
    }

    /**
     * Returns a string representing this medical record.
     * @return a string
     */
    @Override
    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",\n");
        sb.append("MEDICAL RECORD\n");
        sb.append("     Patient ID: ").append(id).append("\n");
        sb.append("     Name: ").append(name).append("\n");
        sb.append("     Date of Birth: ").append(date).append("\n\n");
        if(medicalHistory != null && !medicalHistory.isEmpty()) {
            sb.append("     MEDICAL HISTORY\n");
            for (String history : medicalHistory) {
                sb.append("- ").append(history).append("\n");
            }
        }
        else{
            sb.append("- \n\n");
        }
        sb.append("     CURRENT MEDICATIONS\n");
        if(medications != null && !medications.isEmpty()){
            for(Medication m: medications){
               // sb.append("- ").append(m.toString()).append("\n");
                if(m.getDosage() != null && !m.getDosage().isEmpty()) {
                    sb.append(m.getDosage()).append("\n");

                }
                if (m.getFrequency() != 0){
                    sb.append(" ").append(m.getFrequency());
                }
                sb.append("\n");
            }
        }
        else{
            sb.append("- \n\n");
        }
        sb.append("     CURRENT SYMPTOMS\n");
        if(symptoms != null && !symptoms.isEmpty()){
            for(String s: symptoms){
                sb.append("- ").append(s).append("\n");
            }
        }
        else{
            sb.append("- \n\n");
        }
        return sb.toString().trim();
    }
}
