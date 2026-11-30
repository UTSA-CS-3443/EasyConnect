package edu.utsa.cs3443.easyconnect.model;

/**
 * This class stores general user information shared between doctors and patients
 */
public class User {

    private String name;
    private String password;
    private String email;
    private String address;
    private String gender;
    private String dateOfBirth;
    private String phoneNumber;
    private String id;

    /**
     * Creates a new user object using the given parameters
     *
     * @param id ID
     * @param n name
     * @param p password
     * @param e email
     * @param a address
     * @param g gender
     * @param d date of birth
     * @param pN phone number
     */
    public User(String id, String n, String p, String e, String a, String g, String d, String pN) {
        name = n;
        password = p;
        email = e;
        address = a;
        gender = g;
        dateOfBirth = d;
        phoneNumber = pN;
        this.id = id;
    }

    /**
     * Returns the user's name
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the user's password
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the user's email
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the user's address
     *
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Returns the user's gender
     *
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * Returns the user's date of birth
     *
     * @return the date of birth
     */
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Returns the user's phone number
     *
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Returns the user's ID
     *
     * @return the ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the user's name to a new value
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the user's password to a new value
     *
     * @param password the new password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Sets the user's email to a new value
     *
     * @param email the new email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the user's address to a new value
     *
     * @param address the new address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Sets the user's gender to a new value
     *
     * @param gender the new gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Sets the user's date of birth to a new value
     *
     * @param dateOfBirth the new date of birth
     */
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Sets the user's phone number to a new value
     *
     * @param phoneNumber the new phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Sets the user's ID to a new value
     *
     * @param id the new ID
     */
    public void setId(String id) {
        this.id = id;
    }
}
