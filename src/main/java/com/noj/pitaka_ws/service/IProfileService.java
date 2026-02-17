package com.noj.pitaka_ws.service;

import com.noj.pitaka_ws.model.entity.Profile;
import com.noj.pitaka_ws.model.request.ProfileRequest;

import java.util.Optional;

public interface IProfileService {

    Profile save(ProfileRequest profileRequest);

    Optional<Profile> findById(long id);

}
