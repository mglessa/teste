package com.mglessa.security_teste.dtos.responses;

import com.mglessa.security_teste.entities.enums.UserRole;

public record UserDTO(Long id, String name, String email, UserRole role) {
}