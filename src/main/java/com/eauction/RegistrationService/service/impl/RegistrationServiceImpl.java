package com.eauction.RegistrationService.service.impl;

import com.eauction.RegistrationService.configuration.common.Constants;
import com.eauction.RegistrationService.configuration.common.QueryMaster;
import com.eauction.RegistrationService.configuration.database.MasterDataSource;
import com.eauction.RegistrationService.dao.RegistrationDao;
import com.eauction.RegistrationService.dao.UserRegistrationDao;
import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.model.ResponseMessage;
import com.eauction.RegistrationService.service.RegistrationService;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Objects;


@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final MasterDataSource masterDataSource;
    private final RegistrationDao registrationDao;
    private final UserRegistrationDao userRegistrationDao;


    public RegistrationServiceImpl(MasterDataSource masterDataSource
            , RegistrationDao registrationDao , UserRegistrationDao userRegistrationDao){
        this.masterDataSource = masterDataSource;
        this.registrationDao = registrationDao;
        this.userRegistrationDao = userRegistrationDao;

    }
    public ResponseMessage UserRegistration(UserDto userDto , Logger log){
        ResponseMessage responseMessage = new ResponseMessage();
        try{
            Connection conn = masterDataSource.getMasterDBConnection();
            userDto = setUserModel(userDto ,log);
            boolean isAlreadyExist = userRegistrationDao.existsByPhoneNo(userDto.getMobileNo());
            if(isAlreadyExist){
                responseMessage.setErrorCode(Constants.ERROR_CODES.UserAlreadyExists);
                responseMessage.setMessage(Constants.ERROR_MESSAGE.USER_ALREADY_WITH_MOBILE_NUMBER);
                return responseMessage;
            }else{
                boolean isEmailExist = userRegistrationDao.existsByEmailID(userDto.getEmailId());
                if(isEmailExist){
                    responseMessage.setErrorCode(Constants.ERROR_CODES.UserAlreadyExists);
                    responseMessage.setMessage(Constants.ERROR_MESSAGE.USER_ALREADY_WITH_EMAIL_ID);
                }else{
                    responseMessage = registrationDao.insertIntoUserMstr(userDto,conn,log);
                    if(Constants.ERROR_CODES.NO_ERROR == responseMessage.getErrorCode()){
                        responseMessage = registrationDao.RegisterUser(userDto , conn);

                    }else{
                        return responseMessage;
                    }
                }

            }



        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return responseMessage;
    }


    public UserDto setUserModel(UserDto userDto,Logger log){
        ResponseMessage responseMessage = new ResponseMessage();
        try{
            var userId = registrationDao.generateOrgID(log);
            userDto.setUserId(userId);
            userDto.setIsActive(Constants.STATUS.Active);
            userDto.setUserCategory("ORG");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return userDto ;
    }
}
