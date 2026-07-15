package com.eauction.RegistrationService.dao;

import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.model.ResponseMessage;
import org.slf4j.Logger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.sql.Connection;

public interface RegistrationDao  {
    public ResponseMessage RegisterUser(UserDto userDto , Connection conn);
    public ResponseMessage insertIntoUserMstr(UserDto userDto, Connection conn , Logger log);
    public String generateOrgID(Logger log);

}

