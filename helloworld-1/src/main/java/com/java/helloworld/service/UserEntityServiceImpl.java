package com.java.helloworld.service;

import com.java.helloworld.dto.UserDTO;
import com.java.helloworld.entity.UserEntity;
import com.java.helloworld.mapper.UserDtoToEntityMapper;
import com.java.helloworld.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserEntityServiceImpl implements UserEntityService {

	private final UserEntityRepository userEntityRepository;
	private final UserDtoToEntityMapper mapper;
	
	@Override
	public String addUser(UserDTO user) {
		UserEntity entity = mapper.toUserEntity(user);
		UserEntity results = userEntityRepository.save(entity);
		UserDTO response = mapper.toUserDto(results);
		try {
			return "Added User To Database Successfully! " + response.toString();
		} catch (Exception e) {
			throw new RuntimeException("Error: " + e.getMessage());
		}
	}
}
