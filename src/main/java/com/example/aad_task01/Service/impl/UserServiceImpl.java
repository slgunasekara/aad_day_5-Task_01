package com.example.aad_task01.Service.impl;

import com.example.aad_task01.Repository.OrderRepository;
import com.example.aad_task01.Repository.UserRepository;
import com.example.aad_task01.Service.UserService;
import com.example.aad_task01.dto.UserDTO;
import com.example.aad_task01.entity.Order;
import com.example.aad_task01.entity.User;
import com.example.aad_task01.enumeration.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.example.aad_task01.enumeration.UserRole.CUSTOMER;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final OrderRepository orderService;

    @Override
    public void saveUser(UserDTO userDTO) {
        try {
            if (userDTO.getUserId() == null)
                throw new Exception("User id is null");

            User user = new User();
            user.setUserName(userDTO.getUserName());
            user.setUserContact(userDTO.getUserContact());
            user.setUserAddress(userDTO.getUserAddress());
            user.setRole(userDTO.getRole());

            Optional<Order> optionalOrder = orderService.findById(userDTO.getUserId());

            if(optionalOrder.isPresent())
                throw new Exception("User already exists");

            Order order = optionalOrder.get();
            user.setUserId(order.getOrderId());

            userRepository.save(user);
            log.info("User saved successfully");



        } catch (Exception e){
            log.error("Error in method saveStudent : "+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserDTO> getUserDetails(UserRole userRole) {
        //User Role eka thamai ewanne Front end eken
        try {
            //illanne user dto list ekak nisa user dto daanna puluwan mallak(response list) hadaagaththa mulinma
            List<UserDTO> responseList = new ArrayList<>();

            //global scope ekaka variable ekak thiyagannawa, me malle thiyenne User Obejcts witharai
            List<User> allUsers = new ArrayList<>();

            /// Front end eken ewana roll check
            //front end eken ewana role eka null nadda & e ewana data eka customer da
            //ehema nam user repo eken customerslawa get karanawa,
            if(userRole!=null && userRole.name().equals(CUSTOMER)){
                allUsers = userRepository.getAllCustomers();
                //repository eke Query eka gahanna

            //ehema nathnam(front end eken data ekak ewanne nathnam) employees lawa get karanawa
            } else {
                allUsers = userRepository.getAllEmployees();
                //repository eke Query eka gahanna
            }
            //variable 2ka thiyaganne nathuwa eka table ekkakata genaawa, nathnam mata siddawenawa individually for each daanna ethakota bolier plate wenawa
            //api me kare wena wenama variable deka use karanne nathuwa return type okkoma eka variable scope ekakata (allUsers) genaawa
            //all users kiyana variable ekata
            // meka gaththama thiyena waasiya wenne for each loop eka eka paarin liyanna puluwan,
            // nathnam hama awasthaawakatama eka for each eka gaane liyanna wena nisa

            // target - for eash godak hadala bioiler plate wena eka nawaththala thani for each ekakin wade karaganna eka
            //(variable 2ka thiyaganne nathuwa eka variable ekakata/globle scope variable ekakata (allUsers) genaawa nathnam boiler plate wena nisa)

            //User List ekak for each loop ekaka yawala one by one userge details user dto object ekata set karala add kara response kiyana mallata
            for (User user : allUsers) {
                UserDTO userDTO = new UserDTO();
                userDTO.setUserId(user.getUserId());
                userDTO.setUserName(user.getUserName());
                userDTO.setUserContact(user.getUserContact());
                userDTO.setUserAddress(user.getUserAddress());
                userDTO.setRole(user.getRole());

                responseList.add(userDTO);
            }

            //response dto eka return kara
            return responseList;


        } catch (Exception e){
            log.error("Error in method getUserById : "+e.getMessage());
            throw new RuntimeException(e);
        }
    }



    @Override
    public void updateUser(UserDTO userDTO) {
        try {
            Optional<User> optionalUser = userRepository.findById(userDTO.getUserId());
            if(optionalUser.isEmpty())
                throw new Exception("User not found");

            User user = optionalUser.get();
            user.setUserName(userDTO.getUserName());
            user.setUserContact(userDTO.getUserContact());
            user.setUserAddress(userDTO.getUserAddress());
            user.setRole(userDTO.getRole());
            userRepository.save(user);

        } catch (Exception e){
            log.error("Error in method updateStudent : "+e.getMessage());
            throw new RuntimeException(e);
        }

    }
}
