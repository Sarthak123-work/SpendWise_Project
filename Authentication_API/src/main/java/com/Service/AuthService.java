package com.Service;

import javax.validation.Valid;

import com.DTO.loginreqDTO;
import com.DTO.signUpDTO;
import com.DTO.updatePassDTO;

public interface AuthService {

	public String signUp(@Valid signUpDTO sddto);

	public String signIn(@Valid loginreqDTO lgdto);

	public String updatePass(@Valid updatePassDTO uppdto);

}
