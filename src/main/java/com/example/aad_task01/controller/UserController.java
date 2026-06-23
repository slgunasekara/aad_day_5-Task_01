package com.example.aad_task01.controller;

import com.example.aad_task01.Service.UserService;
import com.example.aad_task01.constant.CommonResponse;
import com.example.aad_task01.dto.UserDTO;
import com.example.aad_task01.enumeration.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.aad_task01.constant.RespondMessage.SUCCESS;
import static com.example.aad_task01.constant.ResponseCode.OPERATION_SUCCESS;

@RestController
@RequestMapping("v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse saveUser(@RequestBody UserDTO userDTO) {
        userService.saveUser(userDTO);
        return new CommonResponse(OPERATION_SUCCESS , SUCCESS);
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getUserDetails(@RequestParam(value = "userRole", required = false) UserRole role) {
        //aniwaaren front end eken user roll ekak ewanna ona nisa required = false daanne na kila hithuwath
        //methanadi null ewuwothne emoloyeesawa hamba wenne eka nisa data eka ewanne nathi awasthawak thiyennath puluwan
        //e nisa required = false daaanawa
        //required false means,front end eken data ekak dena eka aniwaarya na kina eka

        //path variable ekak use karanne nathuwa api methanadi Request Param use kale methana wenne fituration ekak nisa
        ///Filtration walata use karanne - Request Param
        List<UserDTO> userDTOList = userService.getUserDetails(role);
        return new CommonResponse(OPERATION_SUCCESS, userDTOList, SUCCESS);


    }


    @PatchMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateUser(@RequestBody UserDTO userDTO) {
        //frontend eken enne json object ekak sampurna user table ekama update wena nisa, embeded karanawa user DTO kiyana class ekata
        userService.updateUser(userDTO);
        //user service eke method eka call karala ekata user dto pass karanawa
        return new CommonResponse(OPERATION_SUCCESS , SUCCESS);
        //front end ekata common response ekak yawanawa
    }



}
