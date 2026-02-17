package com.noj.pitaka_ws.service.impl;

import com.noj.pitaka_ws.model.entity.Profile;
import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.model.request.ProfileRequest;
import com.noj.pitaka_ws.repository.IProfileRepo;
import com.noj.pitaka_ws.service.IProfileService;
import com.noj.pitaka_ws.service.IUserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileService implements IProfileService {

    private final IProfileRepo profileRepo;
    private final IUserService userService;

    @Autowired
    public ProfileService(IProfileRepo profileRepo, IUserService userService) {
        this.profileRepo = profileRepo;
        this.userService = userService;
    }

    @Override
    public Profile save(ProfileRequest profileRequest){

        User user = userService.findById(profileRequest.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + profileRequest.getUserId()));

        Profile profile = new Profile();
        profile.setUser(user);
        profile.setFirstName(profileRequest.getFirstName());
        profile.setMiddleName(profileRequest.getMiddleName());
        profile.setLastName(profileRequest.getLastName());
        profile.setBirthday(profileRequest.getBirthday());
        profile.setGender(profileRequest.getGender());
        profile.setMobileNumber(profileRequest.getMobileNumber());
        profile.setEmail(profile.getEmail());
        return profileRepo.save(profile);
    }

    @Override
    public Optional<Profile> findById(long profileId){
        return profileRepo.findById(profileId);
    }
}
