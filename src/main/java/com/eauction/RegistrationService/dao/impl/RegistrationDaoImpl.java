package com.eauction.RegistrationService.dao.impl;

import com.eauction.RegistrationService.configuration.common.Constants;
import com.eauction.RegistrationService.configuration.common.QueryMaster;
import com.eauction.RegistrationService.configuration.database.MasterDataSource;
import com.eauction.RegistrationService.dao.RegistrationDao;
import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.model.ResponseMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Objects;

import org.slf4j.Logger;
import org.springframework.stereotype.Repository;

import static org.postgresql.jdbc.EscapedFunctions.INSERT;

@Slf4j
@Repository
public class RegistrationDaoImpl implements RegistrationDao {

    private final MasterDataSource masterDataSource;

    public RegistrationDaoImpl(MasterDataSource masterDataSource){
        this.masterDataSource = masterDataSource;
    }

    public ResponseMessage RegisterUser(UserDto userDto , Connection conn){
        QueryMaster queryMaster = new QueryMaster();
        StringBuilder query = new StringBuilder();
        ArrayList<Object> param = new ArrayList<>();
        ResponseMessage responseMessage = new ResponseMessage();

        int result = 0;
        try{

            query.append("INSERT INTO registration_mstr ");
            query.append("(firm_name,password, phone_no, email,userId, status, created_by) ");
            query.append("VALUES (?, ?, ?, ?, ?, ?,?)");

            param.add(userDto.getFirmName());
            param.add(userDto.getPassword());
            param.add(userDto.getMobileNo());
            param.add(userDto.getEmailId());
            param.add(userDto.getUserId());
            param.add(Constants.STATUS.PENDING);
            param.add("SYSTEM");
            result = queryMaster.updateInsert(query.toString(), param, conn, log);

            if (result > 0) {
                responseMessage.setMessage("User added Successfully");
                responseMessage.setErrorCode(Constants.ERROR_CODES.NO_ERROR);
                log.info(responseMessage.toString());
            } else {
                responseMessage.setMessage("User insertion failed");
                responseMessage.setErrorCode(Constants.ERROR_CODES.TRANSACTION_FAILED);
                log.info(responseMessage.toString());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    return responseMessage;
    }

    public ResponseMessage insertIntoUserMstr(UserDto userDto, Connection conn ,Logger log){
        ResponseMessage responseMessage = new ResponseMessage();
        QueryMaster queryMaster = new QueryMaster();
        StringBuilder query = new StringBuilder();
        ArrayList<Object>param = new ArrayList<>();
        int result =0;
        try{
            query.append("INSERT INTO USER_MSTR (");
            query.append("USER_ID, USER_CATEGORY, USER_NAME, USER_EMAIL, USER_ROLES, ");
            query.append("USER_MOBILE, USER_PASSWORD, IS_ACTIVE, CREATED_ON, ");
            query.append("CREATED_BY, IS_MOCK");
            query.append(") VALUES (");
            query.append("?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?");
            query.append(")");

            param.add(userDto.getUserId());
            param.add(userDto.getUserCategory());
            param.add(userDto.getFirmName());
            param.add(userDto.getEmailId());
            param.add(userDto.getRole());
            param.add(userDto.getMobileNo());
            param.add(userDto.getPassword());
            param.add(userDto.getIsActive());
            param.add("SELF");
            param.add("F");

            result =queryMaster.updateInsert(query.toString(),param,conn,log);
            if (result == 1) {
                responseMessage.setMessage("User Created Successfully ");
                responseMessage.setErrorCode(Constants.ERROR_CODES.NO_ERROR);

            } else {
                responseMessage.setMessage("Insertion failed for userMaster " + userDto.getMobileNo());
                responseMessage.setErrorCode(Constants.ERROR_CODES.TRANSACTION_FAILED);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return responseMessage;
    }
    public String generateOrgID(Logger log) {
        String userId = null;
        Connection conn = null;
        QueryMaster queryMaster = new QueryMaster();
        StringBuilder query = new StringBuilder();
        try {
            conn = masterDataSource.getMasterDBConnection();
            query.append("SELECT NEXTVAL('USER_ID_SEQUENCE')");
            ResultSet rs = queryMaster.select(query.toString(), null, conn, log);
            while (rs.next()) {
                userId = rs.getString("nextval");
            }

        } catch (Exception e) {
            e.getMessage();
        } finally {
            if (Objects.nonNull(conn)) {
                masterDataSource.closeConnection(conn);
            }

        }
        return userId;

    }
}
