package com.example.leaf.model;

import java.util.Collections;
import java.util.List;

import org.springframework.web.bind.annotation.InitBinder;

import com.example.leaf.validation.CourseCode;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Student {

    private String firstName;

    @NotNull(message = "is required")
    @Size(min=1, message = "is required")
    private String lastName;

    private String country;
    private String favLanguage;
    private List<String> favOperatingSystem;

    @NotNull(message = "is required")
    @Min(value = 0, message = "must be between 0-10")
    @Max(value = 10, message = "must be between 0-10")
    private Integer favNumber;

    @Pattern(regexp = "^[a-zA-Z0-9]{5}", message = "only 5 chars/digits")
    private String postalCode;

    @CourseCode(value = "TOPS", message = "must start with TOPS")
    private String courseCode;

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

    public Integer getFavNumber() {
        return favNumber;
    }

    public void setFavNumber(final Integer favNumber) {
        this.favNumber = favNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(final String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(final String courseCode) {
        this.courseCode = courseCode;
    }

}
