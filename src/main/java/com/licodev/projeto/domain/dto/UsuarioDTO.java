package com.licodev.projeto.domain.dto;

import org.springframework.beans.BeanUtils;

import com.licodev.projeto.domain.model.UsuarioEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class UsuarioDTO {

	@EqualsAndHashCode.Include
	private Long id;
	
	private String nome;

	private String login;

	private String email;

	private String senha;
	
	public UsuarioDTO(UsuarioEntity usuario) {
		BeanUtils.copyProperties(usuario, this);
	}
	
	public UsuarioDTO() {
		
	}
}
