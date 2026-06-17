
package com.tiagohilario.helpdesk.dto;

public class UserResponseDto {
	private Long id;
	private String nome;
	private String email;

	
	public UserResponseDto() {}
	
	public UserResponseDto(Long id, String nome, String email) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
	}
	
	
	public Long getId() {
		return id;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}
