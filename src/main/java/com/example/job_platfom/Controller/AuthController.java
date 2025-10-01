package com.example.job_platfom.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.job_platfom.DTO.AuthResponse;
import com.example.job_platfom.DTO.LoginRequest;
import com.example.job_platfom.DTO.RegisterRequest;
import com.example.job_platfom.Entity.User;
import com.example.job_platfom.Service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest request){
		return ResponseEntity.ok(authService.register(request));
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse>login(@RequestBody LoginRequest request){
		return ResponseEntity.ok(authService.login(request));
	}
	 @GetMapping("/users")
	    public List<User> getAllUsers() {
	        return authService.getAllUsers();
	    }

}