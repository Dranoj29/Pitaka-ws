package com.noj.pitaka_ws.controller.impl;

import com.noj.pitaka_ws.controller.IUserController;
import com.noj.pitaka_ws.exception.DedupeException;
import com.noj.pitaka_ws.model.entity.Profile;
import com.noj.pitaka_ws.model.entity.User;
import com.noj.pitaka_ws.model.request.ProfileRequest;
import com.noj.pitaka_ws.model.request.UserRequest;
import com.noj.pitaka_ws.model.response.DefaultResponse;
import com.noj.pitaka_ws.model.response.ProfileResponse;
import com.noj.pitaka_ws.model.response.ResponseBody;
import com.noj.pitaka_ws.model.response.UserResponse;
import com.noj.pitaka_ws.service.IProfileService;
import com.noj.pitaka_ws.service.IUserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("v1/user")
public class UserController implements IUserController {

    private final IUserService userService;
    private final IProfileService profileService;

    @Autowired
    public UserController(IProfileService profileService, IUserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    @PostMapping
    @Override
    public ResponseEntity<DefaultResponse> saveUser(@RequestBody @Valid UserRequest userRequest){

        try {
            User user = userService.save(userRequest);
            return ResponseEntity.ok(
                    new ResponseBody(
                            "User successfully save.",
                            new UserResponse(user)
                    )
            );
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new DefaultResponse(e.getMessage()));
        }

    }

    @GetMapping("/{mobileNumber}")
    @Override
    public ResponseEntity<DefaultResponse>  findUserByMobileNumber(@PathVariable String mobileNumber){
        Optional<User> user = userService.findUserByMobileNumber(mobileNumber);

        return user.<ResponseEntity<DefaultResponse>>map(value -> ResponseEntity.ok(
                new ResponseBody(
                        "User successfully retrieve.",
                        new UserResponse(value)
                )
        )).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new DefaultResponse("No User found.")));

    }

    @PostMapping("/profile")
    @Override
    public ResponseEntity<DefaultResponse> saveProfile(@RequestBody @Valid ProfileRequest profileRequest){
        try {
            Profile profile = profileService.save(profileRequest);
            return ResponseEntity.ok(
                    new ResponseBody(
                            "Profile successfully save.",
                            new ProfileResponse(profile)
                    )
            );
        } catch (DedupeException e){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new DefaultResponse(e.getMessage()));
        }
    }

    @GetMapping("/profile/{id}")
    @Override
    public ResponseEntity<DefaultResponse> findProfileById(@PathVariable long id) {
        Optional<Profile> profile = profileService.findById(id);
        return profile.<ResponseEntity<DefaultResponse>>map(value -> ResponseEntity.ok(
                new ResponseBody(
                        "Profile successfully retrieved.",
                        new ProfileResponse(value)
                )
        )).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new DefaultResponse("No profile found")));
    }



}
