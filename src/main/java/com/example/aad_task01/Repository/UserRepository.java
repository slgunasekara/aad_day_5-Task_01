package com.example.aad_task01.Repository;

import com.example.aad_task01.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "SELECT * FROM user WHERE user_role = 'CUSTOMER'", nativeQuery = true)
    List<User> getAllCustomers();
    //SELECT * FROM user WHERE user_role = 'CUSTOMER' - user role eka customer wena siyaluma user data tika denna

    @Query(value = "SELECT * FROM user WHERE user_role <> 'CUSTOMER'", nativeQuery = true)
    List<User> getAllEmployees();
    // <> = not equal
    //SELECT * FROM user WHERE user_role <> 'CUSTOMER' - user role eka customer nowena siyaluma user data tika denna
}
