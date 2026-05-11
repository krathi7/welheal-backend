
package com.welheal.welheal_backend.repository;
import java.util.List;

import com.welheal.welheal_backend.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    List<User> findByRole(String role);
    User findByPatientId(String patientId);
    
    

}