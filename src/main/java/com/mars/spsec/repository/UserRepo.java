package com.mars.spsec.repository;

import com.mars.spsec.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<Users, Integer> {
    Users findByUsername(String username);

    Users findUsersByUsername(String username);
}
