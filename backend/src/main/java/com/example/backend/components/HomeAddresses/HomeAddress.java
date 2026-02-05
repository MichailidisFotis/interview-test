package com.example.backend.components.HomeAddresses;


import com.example.backend.helpers.ValidationGroups;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public class HomeAddress implements ValidationGroups {

    private String id;

    @JsonProperty("road")
    @NotEmpty(message="Road name is not allowed to be empty" , groups ={OnCreate.class})
    private String road;

    @JsonProperty("number")
    @NotEmpty(message="Road Number is not allowed to be empty" , groups ={OnCreate.class})
    private int number;

    @JsonProperty("city")
    @NotEmpty(message="City is not allowed to be empty" , groups ={OnCreate.class})
    private String city;

    public HomeAddress() {
    }

    public HomeAddress(String ID, String Road, int Number, String City) {
        this.id = ID;
        this.road = Road;
        this.number = Number;
        this.city = City;
    }

    public String getID() {
        return id;
    }

    public void setID(String ID) {
        this.id = ID;
    }

    public String getRoad() {
        return road;
    }

    public void setRoad(String road) {
        this.road = road;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "HomeAddress{" +
                "ID='" + id + '\'' +
                ", Road='" + road + '\'' +
                ", Number=" + number +
                ", City='" + city + '\'' +
                '}';
    }
}
