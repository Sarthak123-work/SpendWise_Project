package com.DTO;

import javax.persistence.Column;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class updatePassDTO {

	@Email(message = "Invalid email format")
	@NotBlank(message = "Email is required")
	private String email;

	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String pwd;
	
	@Column(name = "pwd_updated")
    private String pwdUpdated;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getPwdUpdated() {
		return pwdUpdated;
	}

	public void setPwdUpdated(String pwdUpdated) {
		this.pwdUpdated = pwdUpdated;
	}

	public updatePassDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public updatePassDTO(@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email,
			@NotBlank(message = "Password is required") @Size(min = 6, message = "Password must be at least 6 characters") String pwd,
			String pwdUpdated) {
		super();
		this.email = email;
		this.pwd = pwd;
		this.pwdUpdated = pwdUpdated;
	}

	@Override
	public String toString() {
		return "updatePassDTO [email=" + email + ", pwd=" + pwd + ", pwdUpdated=" + pwdUpdated + "]";
	}
	
	
	
}
