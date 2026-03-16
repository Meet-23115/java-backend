package com.meet.backend.user;

import org.springframework.data.jpa.repository.JpaRepository;

import com.meet.backend.user.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByName(String name);

}