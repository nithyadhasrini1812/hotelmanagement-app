package com.example.hotefront.Repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotefront.Modal.User;

public interface UserRepository extends JpaRepository<User, Long >{

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
    
}
