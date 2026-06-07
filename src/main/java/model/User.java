package model;

import java.time.LocalDateTime;

public class User {
    //One-line comment

    /*
    Multiple
    line
    comment
     */


//TODO: chto sdelatj potom

    //-------ATTRIBUTES - SVOJSTVA OBJEKTA (PEREMENNAJA)--------


    private String firstName;
    private String lastName;
    private LocalDateTime birthDate;
    private String email;
    private String phoneNumber;
    private String gender;
    private boolean active;

    //------GETTERS/SETTERS----POLUCHITJ I ZAPISATJ INFU IZ ATTRIBUTES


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

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber.replaceAll(" ", "");
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    //---------CUSTOM METHODS----------
    public  void printWelcomeMessage() {
        System.out.println("Welcome, " +  firstName + " " + lastName);
    }
}
