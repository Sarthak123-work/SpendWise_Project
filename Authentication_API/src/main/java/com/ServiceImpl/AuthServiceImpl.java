package com.ServiceImpl;

import javax.validation.Valid;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.DTO.loginreqDTO;
import com.DTO.signUpDTO;
import com.DTO.updatePassDTO;
import com.Entity.User;
import com.Exceptions.UserAlreadyExisted;
import com.Exceptions.UserNotFound;
import com.Exceptions.invalidPassword;
import com.Repo.AuthenticationRepo;
import com.Service.AuthService;
import com.Service.JwtService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService{
	
	@Autowired
	private AuthenticationRepo authrepo;
	 
	 @Autowired
	 private ModelMapper modelMapper; 
	 
	 @Autowired
	 private PasswordEncoder passEnc;
	 
	 @Autowired
	 private AuthenticationManager authenticationManager;
	 
	 @Autowired
	 private JwtService jwtService;
	
	@Override
	public String signUp(@Valid signUpDTO sddto) {
		User usr = authrepo.findByEmail(sddto.getEmail());
		
		if(usr!=null) {
			throw new UserAlreadyExisted("User Already Existed!");
		}
		
		User newUser = modelMapper.map(sddto, User.class);
		newUser.setPwd(passEnc.encode(sddto.getPwd()));

//		User newUser = new User();
//		newUser.setName(sddto.getName());
//		newUser.setEmail(sddto.getEmail());
//		newUser.setPhno(sddto.getPhno());
//		newUser.setPwd(sddto.getPwd());
	
		User usr2=authrepo.save(newUser);
		log.info("After User Persists"+usr2);
		log.info("Received DTO: {}", sddto);

		
		return "User Successfully Signed Up!!";
	}

	@Override
	public String signIn(@Valid loginreqDTO lgdto) {
		
		User usr=authrepo.findByEmail(lgdto.getEmail());
		if(usr==null) {
			log.info("User Not Found with this Email");
			throw new UserNotFound("User Not found");
		}
		
		if (!passEnc.matches(lgdto.getPwd(), usr.getPwd())) {
		    log.info("Invalid current password for user: {}", lgdto.getEmail());
		    throw new invalidPassword("Invalid current password");
		}
		
		authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                lgdto.getEmail(),
	                lgdto.getPwd()
	            )
	        );
		
		User usr2=authrepo.save(usr);
		String token=jwtService.generateToken(usr2);
		
		log.info("User logged in successfully: {}", usr.getEmail());
		
		return "Login Successfully!"+"\n"+lgdto.getEmail()+"\n"+"Token:"+token;
	}

	@Override
	public String updatePass(@Valid updatePassDTO uppdto) {
		
		User usr=authrepo.findByEmail(uppdto.getEmail());
		
		if(usr==null) {
			log.info("User Not Found with this Email");
			throw new UserNotFound("User Not found");
		}
		
		if (!passEnc.matches(uppdto.getPwd(), usr.getPwd())) {
		    log.info("Invalid current password for user: {}", uppdto.getEmail());
		    throw new invalidPassword("Invalid current password");
		}
		usr.setPwd(passEnc.encode(uppdto.getPwdUpdated()));
		usr.setPwdUpdated(java.time.LocalDateTime.now().toString());
		authrepo.save(usr);
		
		return "Pasword changed Successfully!";
	}

}
