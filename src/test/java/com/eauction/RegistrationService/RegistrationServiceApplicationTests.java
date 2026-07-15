package com.eauction.RegistrationService;

import com.eauction.RegistrationService.dao.RegistrationDao;
import com.eauction.RegistrationService.dao.UserRegistrationDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RegistrationServiceApplicationTests {

	@Autowired
	private UserRegistrationDao registrationDao;

	@Test
	void contextLoads() {

	}

	@Test
	void check(){
		boolean isexist = registrationDao.existsByPhoneNo("7620274333");
		if(isexist){
			System.out.println("User exist");
		}else{
			System.out.println("User not exist");
		}

	}




}
