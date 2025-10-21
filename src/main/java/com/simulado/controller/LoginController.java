package com.simulado.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.simulado.entity.Login;
import com.simulado.service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class LoginController {
	private final LoginService loginService;
	
	@PostMapping("/auth")
	  public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
		Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());
		
		if (authenticatedUser != null) {
			//Retorna 200 ok com os dados do usuário (sem a senha) se a autenticação for bem sucedida
			authenticatedUser.setPassword(null); // Nunca retorna a senha para o front-end
			return ResponseEntity.ok(authenticatedUser);
		}
		//Retorna 401 Unuathorized se as credenciais estiverem incorretas
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Login> getLoginById(@PathVariable Long id) {
		Login login = loginService.buscaLoginId(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Login>> buscarTodosLoginControl() {
		List<Login> login = loginService.buscaTodosLogin();
		return ResponseEntity.ok(login);
	}

	@PostMapping("/register")
	public ResponseEntity<Login> criarLogin(@RequestBody @Valid Login Login) {
		Login criarLogin = loginService.salvaLogin(Login);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarLogin);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Login> update(@PathVariable Long id, @RequestBody @Valid Login login) {
		Login alterarLogin = loginService.alterarLogin(id, login);
		if (alterarLogin != null) {
			return ResponseEntity.ok(alterarLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Login> deleteLogin(@PathVariable Long id) {
		boolean deleted = loginService.apagarLogin(id);
		if (deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
