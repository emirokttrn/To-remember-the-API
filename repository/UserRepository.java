package com.emir.usersystem.repository;

import com.emir.usersystem.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Integer> {
    List<User> findAllByOrderByNameAsc();
    List<User> findAllByOrderByCretedtimeAsc();

}
