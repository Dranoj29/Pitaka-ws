package com.noj.pitaka_ws.model.request;

import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;

public class ProfileRequest {

    @NotEmpty(message = "UserId is Required")
    private Long userId;

    @NotEmpty(message = "FirstName is Required")
    private String firstName;
    private String middleName;
    @NotEmpty(message = "LastName is Required")
    private String lastName;

    @NotEmpty(message = "Birthday is Required")
    private LocalDate birthday;
    @NotEmpty(message = "Gender is Required")
    private String gender;

    @NotEmpty(message = "Mobile Number is Required")
    private String mobileNumber;
    @NotEmpty(message = "Email is Required")
    private String email;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
