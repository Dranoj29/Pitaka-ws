package com.noj.pitaka_ws.controller;

import com.noj.pitaka_ws.model.request.ProfileRequest;
import com.noj.pitaka_ws.model.request.UserRequest;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "User")
public interface IUserController {
    @PostMapping
    ResponseEntity<DefaultResponse> saveUser(@RequestBody @Valid UserRequest userRequest);

    @GetMapping("/{mobileNumber}")
    ResponseEntity<DefaultResponse>  findUserByMobileNumber(@PathVariable String mobileNumber);

    @PostMapping("/profile")
    ResponseEntity<DefaultResponse> saveProfile(@RequestBody @Valid ProfileRequest profileRequest);

    @GetMapping("/profile/{id}")
    ResponseEntity<DefaultResponse> findProfileById(@PathVariable long id);
}
