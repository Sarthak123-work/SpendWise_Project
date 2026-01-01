package com.Controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.loginreqDTO;
import com.DTO.signUpDTO;
import com.DTO.updatePassDTO;
import com.Service.AuthService;

import lombok.extern.slf4j.Slf4j;



@RestController
@RequestMapping("/ExTr/Auth")
@Slf4j
public class AuthController {
	
	@Autowired
	private AuthService authservice;
	
	
	@PostMapping("/signUp")
	public ResponseEntity<?> signUp(@Valid @RequestBody signUpDTO sddto){
		log.info("Incoming request body: {}", sddto);
		return new ResponseEntity<>(authservice.signUp(sddto), HttpStatus.CREATED);
	}

	@PostMapping("/signIn")
	public ResponseEntity<?> signIn(@Valid @RequestBody loginreqDTO lgdto){
		log.info("Incoming request body: {}", lgdto);
		return new ResponseEntity<>(authservice.signIn(lgdto),HttpStatus.CREATED);
		
	}
	
	@PostMapping("/updatePass")
	public ResponseEntity<?> updatePass(@Valid @RequestBody updatePassDTO uppdto){
		
		return new ResponseEntity<>(authservice.updatePass(uppdto),HttpStatus.OK);
		
	}
		
}
