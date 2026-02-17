package com.noj.pitaka_ws.model.request;


import jakarta.validation.constraints.NotEmpty;

public class UserRequest {
    @NotEmpty(message = "Mobile Number is Required")
    private String mobileNumber;
    @NotEmpty(message = "Password is Required")
    private String password;

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
