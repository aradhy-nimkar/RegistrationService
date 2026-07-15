package com.eauction.RegistrationService.service;

import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.model.ResponseMessage;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;

public interface RegistrationService {
    public ResponseMessage UserRegistration(UserDto userDto, Logger log);
}

