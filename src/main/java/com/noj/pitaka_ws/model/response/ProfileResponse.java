package com.noj.pitaka_ws.model.response;

import com.noj.pitaka_ws.model.entity.Profile;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProfileResponse {

    private long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate birthday;
    private String gender;
    private String mobileNumber;
    private String email;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;

    public ProfileResponse() {
    }

    public ProfileResponse(long id, String firstName, String middleName, String lastName, LocalDate birthday, String gender, String mobileNumber, String email, LocalDateTime createAt, LocalDateTime updatedAt) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.createAt = createAt;
        this.updatedAt = updatedAt;
    }

    public ProfileResponse(Profile profile) {
        this.id = profile.getId();
        this.firstName = profile.getFirstName();
        this.middleName = profile.getMiddleName();
        this.lastName = profile.getLastName();
        this.birthday = profile.getBirthday();
        this.gender = profile.getGender();
        this.mobileNumber = profile.getMobileNumber();
        this.email = profile.getEmail();
        this.createAt = profile.getCreateAt();
        this.updatedAt = profile.getUpdatedAt();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
