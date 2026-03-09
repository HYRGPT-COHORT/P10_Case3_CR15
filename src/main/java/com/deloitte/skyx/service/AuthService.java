package com.deloitte.skyx.service;

import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.LoginResponseDto;
import com.deloitte.skyx.dto.SignupDto;
import com.deloitte.skyx.dto.SignupResponseDto;

/**
 * Authentication use-cases exposed to controllers.
 */
public interface AuthService {
  /**
   * Registers a new account.
   */
  SignupResponseDto signup(SignupDto signupDto);

  /**
   * Validates credentials for login.
   */
  LoginResponseDto login(LoginDto loginDto);
}
