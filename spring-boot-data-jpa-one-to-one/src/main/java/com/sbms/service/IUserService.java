package com.sbms.service;

import java.util.List;

import com.sbms.dto.UserDto;

public interface IUserService {

	void createUserProfile(UserDto userDto);
	
	List<UserDto> getAllUserProfiles();
}
