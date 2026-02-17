package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.model.request.UserRequest;

import java.util.Optional;

public interface IUserService {

    User save(UserRequest userRequest) throws IllegalArgumentException;

    Optional<User> findUserByMobileNumber(String mobileNumber);

    Optional<User> findById(long id);
}
