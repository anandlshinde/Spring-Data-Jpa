package com.sbms.mapper;

import org.springframework.stereotype.Repository;

import com.sbms.dto.UserDto;
import com.sbms.entity.User;
import com.sbms.entity.UserProfile;

@Repository
public class UserMapper {
	
	public User toEntity(UserDto userDto) {
		UserProfile profile=new UserProfile(userDto.getAddress(),userDto.getPhone());
		User user=new User(userDto.getName(),userDto.getEmail(),profile);
		profile.setUser(user);
		return user;
	}
	
	public UserDto toDto(User user) {
		UserDto userDto=new UserDto();
		userDto.setId(user.getId());
		userDto.setName(user.getName());
		userDto.setEmail(user.getEmail());
		userDto.setAddress(user.getUserProfile().getAddress());
		userDto.setPhone(user.getUserProfile().getPhone());
		return userDto;
	}

}
