package com.sbms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sbms.dto.UserDto;
import com.sbms.service.IUserService;

@SpringBootApplication
public class SpringBootDataJpaOneToOneApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDataJpaOneToOneApplication.class, args);
	}
	
	@Autowired
	private IUserService iUserService;
	@Override
	public void run(String... args) throws Exception {
		UserDto userDto=new UserDto();
		userDto.setName("Anand Shinde");
		userDto.setEmail("alshinde@gmail.com");
		userDto.setPhone("9272106176");
		userDto.setAddress("Phaltan");
		iUserService.createUserProfile(userDto);
		
		
		List<UserDto>users=iUserService.getAllUserProfiles();
		
		users.forEach(user -> {
			System.out.print(user);
		});
	}

}
