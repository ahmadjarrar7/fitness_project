package model;

public class Person {
    private String firstName;
    private String lastName;
    private int id;
    private String email;

    /***
     * The constructor of the Person class
     *
     * @param firstName the first name of the person
     * @param lastName the last name of the person
     * @param id the id of the person
     * @param email the email of the person
     */
    public Person(String firstName, String lastName, int id, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.email = email;
    }

    public Person() {
    }

    /***
     * The getter of the firstName
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public int getID() {
        return id;
    }
    public void setID(int id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}