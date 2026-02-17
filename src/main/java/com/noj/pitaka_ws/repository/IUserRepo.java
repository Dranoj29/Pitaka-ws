package com.noj.pitaka_ws.repository;

import com.noj.pitaka_ws.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepo extends JpaRepository<User, Long> {

    Optional<User> findByMobileNumber(String mobileNumber);
}
