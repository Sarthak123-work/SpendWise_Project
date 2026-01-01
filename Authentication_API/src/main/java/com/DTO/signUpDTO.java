package com.DTO;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Digits;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class signUpDTO {
	@NotBlank(message = "Name is required")
    @Size(min = 2 , max = 100, message = "Name must be 2-100 characters")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @Digits(integer = 10, fraction = 0, message = "Phone number must be 10 digits")
    private Long phno;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String pwd;

    public signUpDTO() {}

    public signUpDTO(String name, String email, Long phno, String pwd) {
        this.name = name;
        this.email = email;
        this.phno = phno;
        this.pwd = pwd;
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

    @Override
    public String toString() {
        return "signUpDTO [name=" + name + ", email=" + email + ", phno=" + phno + ", pwd=" + pwd + "]";
    }
    
    
    
    

}
