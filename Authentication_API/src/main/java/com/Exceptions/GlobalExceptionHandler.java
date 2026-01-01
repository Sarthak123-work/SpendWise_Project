package com.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value = UserNotFound.class)
	public ResponseEntity<?> handleUserNotFound(){
		log.warn("User not found with given email");
		 
		return new ResponseEntity<>("User Not Found",HttpStatus.OK);
	}
	
	@ExceptionHandler(value = invalidPassword.class)
	public ResponseEntity<?> handleInvalidPassword(){
		log.warn("Password is Invalid");
		 
		return new ResponseEntity<>("Invalid Password",HttpStatus.OK);
	}
	
	@ExceptionHandler(value = UserAlreadyExisted.class)
	public ResponseEntity<?> handleUserAlreadyExisted(){
		log.warn("User already exists with given email");
		 
		return new ResponseEntity<>("User Already Exists!!",HttpStatus.OK);
	}

}
