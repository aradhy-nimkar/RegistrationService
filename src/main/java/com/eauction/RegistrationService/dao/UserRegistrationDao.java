package com.eauction.RegistrationService.dao;

import com.eauction.RegistrationService.dto.UserDto;
import com.eauction.RegistrationService.entity.RegistrationMstrEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRegistrationDao extends JpaRepository<RegistrationMstrEntity,String> {

    boolean existsByPhoneNo(String phoneNO);
    boolean existsByEmailID(String email);

}
