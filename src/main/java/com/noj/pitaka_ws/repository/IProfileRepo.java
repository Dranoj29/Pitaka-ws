package com.noj.pitaka_ws.repository;

import com.noj.pitaka_ws.model.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProfileRepo extends JpaRepository<Profile, Long> {

}
