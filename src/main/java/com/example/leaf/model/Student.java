package com.example.leaf.model;

import java.util.Collections;
import java.util.List;

public class Student {

    private String firstName;
    private String lastName;
    private String country;
    private String favLanguage;
    private List<String> favOperatingSystem;

    public Student() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(final String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(final String lastName) {
        this.lastName = lastName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(final String country) {
        this.country = country;
    }

    public String getFavLanguage() {
        return favLanguage;
    }

    public void setFavLanguage(final String favLanguage) {
        this.favLanguage = favLanguage;
    }

    public List<String> getFavOperatingSystem() {
        return favOperatingSystem;
    }

    public void setFavOperatingSystem(final List<String> favOperatingSystem) {
        this.favOperatingSystem = favOperatingSystem;
    }

}
