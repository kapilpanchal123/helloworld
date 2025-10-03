package com.java.helloworld.mapper;

import com.java.helloworld.dto.UserDTO;
import com.java.helloworld.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDtoToEntityMapper {

	@Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
	@Mapping(target = "createdBy", constant = "admin")
	@Mapping(target = "changedAt", expression = "java(java.time.LocalDateTime.now())")
	@Mapping(target = "changedBy", constant = "admin")
	UserEntity toUserEntity(UserDTO user);

	UserDTO toUserDto(UserEntity entity);
}
