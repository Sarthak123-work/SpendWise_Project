package com.Entity;


import java.util.Collection;
import java.util.Collections;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Digits;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.lang.NonNull;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;


import lombok.extern.slf4j.Slf4j;

@Entity
@Slf4j
public class User /*implements CustomerUserDetails */{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "name", nullable = false, length = 100)
    @NotBlank(message = "Name is required")
    @Size(min = 2 , max = 100, message = "Name must be 2-100 characters")
    private String name;

    @Column(name = "email", unique = true, nullable = false, length = 150)
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @Column(name = "phno")
    @Digits(integer = 10, fraction = 0, message = "Phone number must be 10 digits")
    private Long phno;

    @Column(name = "pwd", nullable = false)
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String pwd;
    
    @Column(name = "pwd_updated")
    private String pwdUpdated;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getPhno() {
		return phno;
	}

	public void setPhno(Long phno) {
		this.phno = phno;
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


	public User(Integer userId,
			@NotBlank(message = "Name is required") @Size(min = 2, max = 100, message = "Name must be 2-100 characters") String name,
			@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email,
			@Digits(integer = 10, fraction = 0, message = "Phone number must be 10 digits") Long phno,
			@NotBlank(message = "Password is required") @Size(min = 6, message = "Password must be at least 6 characters") String pwd,
			String pwdUpdated) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.phno = phno;
		this.pwd = pwd;
		this.pwdUpdated = pwdUpdated;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", phno=" + phno + ", pwd=" + pwd
				+ ", pwdUpdated=" + pwdUpdated + "]";
	}

//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		return Collections.emptyList();
//	}
//
//	@Override
//	public boolean isAccountNonExpired() {
//		log.debug("isAccountNonExpired()");
//		return true;
//	}
//
//	@Override
//	public boolean isAccountNonLocked() {
//		log.debug("isAccountNonLocked()");
//		return true;
//	}
//
//	@Override
//	public boolean isCredentialsNonExpired() {
//		log.debug("isCredentialsNonExpired()");
//		return true;
//	}
//
//	@Override
//	public boolean isEnabled() {
//		log.debug("isEnabled()");
//		return true;
//	}
//
//	@Override
//	public String getPassword() {
//		return this.pwd;
//	}
//
//	@Override
//	public String getUsername() {
//		return this.email;
//	}
//	
	
    
    

}
