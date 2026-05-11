package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.User;
import com.welheal.welheal_backend.service.UserService;
import com.welheal.welheal_backend.dto.LoginRequest;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

 @Autowired
private UserService userService;  

    // REGISTER USER

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        userService.registerUser(user);

        return "User registered successfully!";
    }

    @PostMapping("/login")
public Object loginUser(
        @RequestBody LoginRequest loginRequest) {

    User user = userService.loginUser(loginRequest);

    if (user != null) {

        return user;
    }

    return "Invalid email or password";
}
// GET ALL DOCTORS

@GetMapping("/doctors")
public List<User> getDoctors(){

    return userService.getDoctors();
}
// SEARCH PATIENT USING PATIENT ID


// GET ALL USERS

@GetMapping
public List<User> getAllUsers(){

    return userService.getAllUsers();
}

// UPDATE DOCTOR STATUS

@PutMapping("/{id}/status")

public User updateDoctorStatus(

        @PathVariable Long id,

        @RequestParam String status){

    return userService
            .updateDoctorStatus(
                    id,
                    status
            );
}
// SEARCH PATIENT BY PATIENT ID

@GetMapping("/patient/{patientId}")

public User getPatientByPatientId(

        @PathVariable
        String patientId){

    return userService
            .getPatientByPatientId(
                    patientId
            );
}

}
