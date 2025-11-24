package com.mglessa.security_teste.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mglessa.security_teste.dtos.mappers.UserMapper;
import com.mglessa.security_teste.dtos.requests.UserCreateDTO;
import com.mglessa.security_teste.dtos.requests.UserUpdateDTO;
import com.mglessa.security_teste.dtos.responses.UserDTO;
import com.mglessa.security_teste.entities.User;
import com.mglessa.security_teste.exceptions.DatabaseException;
import com.mglessa.security_teste.exceptions.ResourceNotFoundException;
import com.mglessa.security_teste.repositories.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public List<UserDTO> findAll() {
		return userMapper.toDTOList(userRepository.findAll());
	}

	public UserDTO findById(Long id) {
		return userRepository.findById(id).map(userMapper::toDTO)
				.orElseThrow(() -> new ResourceNotFoundException("Usuário [id=" + id + "] não encontrado"));
	}

	public UserDTO create(UserCreateDTO dto) {
		User user = userMapper.toEntity(dto);
		user.setPassword(passwordEncoder.encode(dto.password()));
		User saved = userRepository.save(user);
		return userMapper.toDTO(saved);
	}

	public UserDTO update(Long id, UserUpdateDTO dto) {
		User entity = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Id " + id + " não encontrado"));

		this.updateData(dto, entity);

		User saved = userRepository.save(entity);

		return userMapper.toDTO(saved);

	}

	private void updateData(UserUpdateDTO dto, User entity) {
		entity.setName(dto.name());
		entity.setEmail(dto.email());
		entity.setPassword(passwordEncoder.encode(dto.password()));
		entity.setRole(dto.role());
	}

	public void delete(Long id) {
		try {
			if (!userRepository.existsById(id)) {
				new ResourceNotFoundException("Id " + id + " não encontrado");
			}

			userRepository.deleteById(id);
		} catch (DataIntegrityViolationException e) {
			throw new DatabaseException(e.getMessage());
		}

	}

}
