package com.mglessa.security_teste.dtos.requests;

import com.mglessa.security_teste.entities.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(

		@NotBlank(message = "Nome é obrigatório") @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres") String name,

		@NotBlank(message = "Email é obrigatório") @Email(message = "Email inválido") String email,

		@NotBlank(message = "Senha é obrigatória") @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres") String password,

		@NotNull(message = "Role é obrigatório") UserRole role) {
}