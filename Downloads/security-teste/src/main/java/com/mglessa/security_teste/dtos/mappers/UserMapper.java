package com.mglessa.security_teste.dtos.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.mglessa.security_teste.dtos.requests.UserCreateDTO;
import com.mglessa.security_teste.dtos.requests.UserUpdateDTO;
import com.mglessa.security_teste.dtos.responses.UserDTO;
import com.mglessa.security_teste.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

	UserDTO toDTO(User user);

	List<UserDTO> toDTOList(List<User> users);

	@Mapping(target = "id", ignore = true)
	User toEntity(UserCreateDTO dto);

	@Mapping(target = "id", ignore = true)
	User toEntity(UserUpdateDTO dto);

}
