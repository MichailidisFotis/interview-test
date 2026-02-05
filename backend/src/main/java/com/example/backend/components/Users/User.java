package com.example.backend.components.Users;

import com.example.backend.components.HomeAddresses.HomeAddress;
import com.example.backend.components.WorkAddresses.WorkAddress;

import com.example.backend.helpers.ValidationGroups;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class User implements ValidationGroups {

    private String ID;

    @NotEmpty(message="Name is not allowed to be empty" , groups ={OnCreate.class})
    private String Name;

    @NotEmpty(message="Surname is not allowed to be empty" , groups ={OnCreate.class})
    private String Surname;

    @NotEmpty(message="Gender is not allowed to be empty" , groups ={OnCreate.class})
    private String Gender;

    @NotEmpty(message="Birthdate is not allowed to be empty" , groups ={OnCreate.class})
    private String Birthdate;

    private List<String> homeAddresses;
    private List<String> workAddresses;

    public User() {}

    public User(String ID, String Name, String Surname, String Gender,
                String Birthdate,
                List<String> homeAddresses,
                List<String> workAddresses) {

        this.ID = ID;
        this.Name = Name;
        this.Surname = Surname;
        this.Gender = Gender;
        this.Birthdate = Birthdate;
        this.homeAddresses = homeAddresses;
        this.workAddresses = workAddresses;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSurname() {
        return Surname;
    }

    public void setSurname(String surname) {
        Surname = surname;
    }

    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getBirthdate() {
        return Birthdate;
    }

    public void setBirthdate(String birthdate) {
        Birthdate = birthdate;
    }

    public List<String> getHomeAddresses() {
        return homeAddresses;
    }

    public void setHomeAddresses(List<String> homeAddresses) {
        this.homeAddresses = homeAddresses;
    }

    public List<String> getWorkAddresses() {
        return workAddresses;
    }

    public void setWorkAddresses(List<String> workAddresses) {
        this.workAddresses = workAddresses;
    }

    @Override
    public String toString() {
        return "User{" +
                "ID='" + ID + '\'' +
                ", Name='" + Name + '\'' +
                ", Surname='" + Surname + '\'' +
                ", Gender='" + Gender + '\'' +
                ", Birthdate='" + Birthdate + '\'' +
                ", HomeAddresses=" + homeAddresses +
                ", WorkAddresses=" + workAddresses +
                '}';
    }
}
