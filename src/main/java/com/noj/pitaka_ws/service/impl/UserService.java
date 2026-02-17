package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.enums.UserRole;
import com.noj.pitaka_ws.enums.UserStatus;
import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.model.request.UserRequest;
import com.noj.pitaka_ws.repository.IUserRepo;
import com.noj.pitaka_ws.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements IUserService {

    private final IUserRepo userRepo;

    @Autowired
    public UserService(IUserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User save(UserRequest userRequest) throws IllegalArgumentException {
        if(findUserByMobileNumber(userRequest.getMobileNumber()).isPresent()){
            throw new IllegalArgumentException("Mobile Number already in use.");
        }

        User user = new User();
        user.setMobileNumber(userRequest.getMobileNumber());
        user.setPassword(userRequest.getPassword());
        user.setHashPassword(userRequest.getPassword());
        user.setRole(UserRole.USER);
        user.setStatus(UserStatus.ACTIVE);
        return userRepo.save(user);
    }

    @Override
    public Optional<User> findUserByMobileNumber(String mobileNumber){
        return userRepo.findByMobileNumber(mobileNumber);
    }

    @Override
    public Optional<User> findById(long id){
        return userRepo.findById(id);
    }

}
