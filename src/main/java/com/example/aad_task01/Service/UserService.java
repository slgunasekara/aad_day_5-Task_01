package com.example.aad_task01.Service;

import com.example.aad_task01.dto.UserDTO;
import com.example.aad_task01.enumeration.UserRole;

import java.util.List;

public interface UserService {

    void saveUser(UserDTO userDTO);

    List<UserDTO> getUserDetails(UserRole userRole);

    void updateUser(UserDTO userDTO);
}
