package com.Exceptions;

public class UserAlreadyExisted extends RuntimeException{
	
	public UserAlreadyExisted(String msg) {
		super(msg);
	}

}
