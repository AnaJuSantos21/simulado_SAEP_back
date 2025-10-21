package com.simulado.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.simulado.entity.Login;
import com.simulado.repository.LoginRepository;

@Service
public class LoginService {
private final LoginRepository loginRepository;
	
	@Autowired
	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	public List<Login> buscaTodosLogin() { //get
		return loginRepository.findAll();
	}
	public Login buscaLoginId(Long id) { //get by id
		Optional <Login> Login = loginRepository.findById(id);
		return Login.orElse(null);
	}
	public Login salvaLogin(Login Login) { //post
		return loginRepository.save(Login);
	}
	public Login alterarLogin(Long id, Login alterarP) {  //put
		Optional <Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			alterarP.setId(id);
			return loginRepository.save(alterarP);
		}
		return null;
	}
	public boolean apagarLogin(Long id) { //delete
		Optional <Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
	}
	 public Login authenticate(String username, String password) {
	        Login user = loginRepository.findByUsername(username);

	        // Verifica se o usuário existe e se a senha corresponde
	        if (user != null && user.getPassword().equals(password)) {
	            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
	            return user;
	        }
	        // Retorna null se a autenticação falhar
	        return null;
	    }

}
