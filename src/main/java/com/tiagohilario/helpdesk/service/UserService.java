package com.tiagohilario.helpdesk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.tiagohilario.helpdesk.dto.UserRequestDto;
import com.tiagohilario.helpdesk.dto.UserResponseDto;
import com.tiagohilario.helpdesk.entity.UserEntity;
import com.tiagohilario.helpdesk.exception.ResourceNotFoundException;
import com.tiagohilario.helpdesk.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	public UserResponseDto criar(UserRequestDto userRequestDto) {
		
		UserEntity userEntity = new UserEntity();
		
		userEntity.setNome(userRequestDto.getNome());
		userEntity.setEmail(userRequestDto.getEmail());
		userEntity.setSenha(bCryptPasswordEncoder.encode(userRequestDto.getSenha()));
		
		UserEntity salvo = userRepository.save(userEntity);
		
		return new UserResponseDto(
				salvo.getId(),
				salvo.getNome(),
				salvo.getEmail()
			);
		
		
	}
	
	public List<UserResponseDto> listaUsers(){
		return userRepository.findAll().stream().map(user -> new UserResponseDto(
				user.getId(),
				user.getNome(),
				user.getEmail())).toList();
	}
	
	public UserResponseDto buscarId(Long id){
		UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException( "Usuário nã encontrado"  + id));
		return new UserResponseDto(
				userEntity.getId(),
				userEntity.getNome(),
				userEntity.getEmail());
	}
	
	public UserEntity atualiza(Long id, UserEntity user){
		UserEntity userExistente = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Usuário não encontrado com a ID: " + id));
		userExistente.setNome(user.getNome());
		userExistente.setEmail(user.getEmail());
		userExistente.setSenha(bCryptPasswordEncoder.encode(user.getSenha()));
		return userRepository.save(userExistente);
		
	}
	
	public void excluir(Long id) {
		UserEntity userExcluir = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Usuário não encontrado com a ID: " + id));
		userRepository.delete(userExcluir);
	}
	
	
	
	
}
