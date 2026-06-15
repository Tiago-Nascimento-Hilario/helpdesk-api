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

import com.tiagohilario.helpdesk.entity.UserEntity;		
import com.tiagohilario.helpdesk.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/users")
	public UserEntity criar(@RequestBody UserEntity user ) {
		return userService.criar(user);
	}
	
	@GetMapping("/users")
	public List<UserEntity> listaUsuarios(){
		return userService.listaUsers();
	}
	
	@GetMapping("/users/{id}") 
	public ResponseEntity<UserEntity> consultaId(@PathVariable Long id){
		return userService.buscarId(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PutMapping("/users/{id}")
	public ResponseEntity<UserEntity> atualiza(@PathVariable Long id, @RequestBody UserEntity user){
		UserEntity userAtualizado = userService.atualiza(id, user);
		return ResponseEntity.ok(userAtualizado);
	}
	
	@DeleteMapping("/users/{id}")
	public void excluir(@PathVariable Long id){
		userService.excluir(id);	
	}
	
	
}

