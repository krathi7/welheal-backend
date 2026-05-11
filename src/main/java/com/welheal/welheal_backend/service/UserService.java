package com.welheal.welheal_backend.service;
import com.welheal.welheal_backend.dto.LoginRequest;
import com.welheal.welheal_backend.entity.User;
import com.welheal.welheal_backend.repository.UserRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // REGISTER USER

   public User registerUser(User user) {

    // GENERATE PATIENT ID

    if(user.getRole().equals("PATIENT")){

        String patientId =
                "WH-PAT-" +
                (1000 + (int)(Math.random() * 9000));

        user.setPatientId(patientId);
    }

    return userRepository.save(user);
}
    // LOGIN USER

public User loginUser(LoginRequest loginRequest) {

    User user =
            userRepository.findByEmail(
                    loginRequest.getEmail());

    if (user != null &&
            user.getPassword().equals(
                    loginRequest.getPassword())) {

        return user;
    }

    return null;
}
// FETCH DOCTORS

public List<User> getDoctors(){

    return userRepository
            .findByRole("DOCTOR");
}

// SEARCH PATIENT



// FETCH ALL USERS

public List<User> getAllUsers(){

    return userRepository.findAll();
}

// UPDATE DOCTOR STATUS

public User updateDoctorStatus(

        Long id,

        String status){

    User user =
            userRepository
            .findById(id)
            .orElse(null);

    if(user != null){

        user.setDoctorStatus(
                status
        );

        return userRepository
                .save(user);
    }

    return null;
}
// GET PATIENT BY PATIENT ID

public User getPatientByPatientId(

        String patientId){

    return userRepository
            .findByPatientId(
                    patientId
            );
}
}