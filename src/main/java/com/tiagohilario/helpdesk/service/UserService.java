package com.tiagohilario.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiagohilario.helpdesk.entity.UserEntity;
import com.tiagohilario.helpdesk.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public UserEntity criar(UserEntity user) {
		return userRepository.save(user);
	}
	
	public List<UserEntity> listaUsers(){
		return userRepository.findAll();
	}
	
	public Optional<UserEntity> buscarId(Long id){
		return userRepository.findById(id);
	}
	
	
	
	
}
