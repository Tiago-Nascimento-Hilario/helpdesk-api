package com.tiagohilario.helpdesk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tiagohilario.helpdesk.dto.UserRequestDto;
import com.tiagohilario.helpdesk.dto.UserResponseDto;
import com.tiagohilario.helpdesk.entity.UserEntity;		
import com.tiagohilario.helpdesk.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Operation(summary = "Adiciona usuário")
	@PostMapping("/users")
	public ResponseEntity<UserResponseDto> criar(@Valid @RequestBody UserRequestDto userRequestDto ) {
		return ResponseEntity.ok(userService.criar(userRequestDto));
	}
	
	@Operation(summary = "Lista todos os usuários")
	@GetMapping("/users")
	public List<UserResponseDto> listaUsuarios(){
		return userService.listaUsers();
	}
	
	@Operation(summary = "Lista todos os usuários por id")
	@GetMapping("/users/{id}") 
	public ResponseEntity<UserResponseDto> consultaId(@PathVariable Long id){
		return ResponseEntity.ok(userService.buscarId(id));
				
	}
	
	@Operation(summary = "Atualiza usuário")
	@PutMapping("/users/{id}")
	public ResponseEntity<UserEntity> atualiza(@PathVariable Long id, @RequestBody UserEntity user){
		UserEntity userAtualizado = userService.atualiza(id, user);
		return ResponseEntity.ok(userAtualizado);
	}
	
	@Operation(summary = "Deleta usuário")
	@DeleteMapping("/users/{id}")
	public void excluir(@PathVariable Long id){
		userService.excluir(id);	
	}
	
	
}

