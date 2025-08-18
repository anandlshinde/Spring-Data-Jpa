package com.sbms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sbms.dto.UserDto;
import com.sbms.entity.User;
import com.sbms.mapper.UserMapper;
import com.sbms.repository.UserProfileRepository;
import com.sbms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService{

    private final UserProfileRepository userProfileRepository;
	
	private final UserRepository repository;
	private final UserMapper userMapper;


	@Override
	public void createUserProfile(UserDto userDto) {
		User user=userMapper.toEntity(userDto);
		repository.save(user);
		System.out.print("user profile saved successfully!");
	}

	@Override
	public List<UserDto> getAllUserProfiles() {
		List<User> users=repository.findAll();
		List<UserDto> userList=users.stream().map(user -> userMapper.toDto(user))
		.collect(Collectors.toList());
		return userList;
	}

}
