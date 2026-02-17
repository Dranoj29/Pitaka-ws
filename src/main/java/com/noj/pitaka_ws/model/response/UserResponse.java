package com.noj.pitaka_ws.model.response;

import com.noj.pitaka_ws.enums.UserStatus;
import com.noj.pitaka_ws.model.entity.User;

import java.time.LocalDateTime;

public class UserResponse {
    private long id;
    private String username;
    private String mobileNumber;
    private UserStatus status;
    private LocalDateTime createAt;

    public UserResponse() {
    }

    public UserResponse(long id, String username, String mobileNumber, UserStatus status, LocalDateTime createAt) {
        this.id = id;
        this.username = username;
        this.mobileNumber = mobileNumber;
        this.status = status;
        this.createAt = createAt;
    }

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.mobileNumber = user.getMobileNumber();
        this.status = user.getStatus();
        this.createAt = user.getCreateAt();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
