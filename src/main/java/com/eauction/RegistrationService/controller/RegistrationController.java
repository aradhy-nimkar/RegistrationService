package com.eauction.RegistrationService.controller;

import com.eauction.RegistrationService.dao.UserRegistrationDao;
import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.model.ResponseMessage;
import com.eauction.RegistrationService.service.RegistrationService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.query.UnknownSqlResultSetMappingException;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static java.awt.SystemColor.info;


@Slf4j
@RestController
@RequestMapping("Registration")
@CrossOrigin(origins = "http://localhost:4200")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService ){
        this.registrationService = registrationService;

    }

    @PostMapping("UserRegistration")
    public ResponseMessage userRegistration(@RequestBody UserDto userDto){

        ResponseMessage responseMessage = new ResponseMessage();
        responseMessage =  registrationService.UserRegistration(userDto,log);


        return responseMessage;
    }

}
