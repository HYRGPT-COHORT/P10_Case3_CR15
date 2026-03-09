package com.deloitte.skyx.service.impl;

import com.deloitte.skyx.dao.UserDao;
import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.LoginResponseDto;
import com.deloitte.skyx.dto.SignupDto;
import com.deloitte.skyx.dto.SignupResponseDto;
import com.deloitte.skyx.exception.UserAlreadyExistsException;
import com.deloitte.skyx.exception.UserNotFoundException;
import com.deloitte.skyx.model.User;
import com.deloitte.skyx.service.AuthService;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Default authentication service using {@link UserDao} and BCrypt password hashing.
 */
@Service
public class AuthServiceImpl implements AuthService {

  private final UserDao userDao;
  /**
   * Performs bcrypt password encoder operation.
   * @return operation result
   */
  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  /**
   * Performs auth service impl operation.
   * @param userDao parameter value
   */
  public AuthServiceImpl(UserDao userDao) {
    this.userDao = userDao;
  }

  /**
   * Performs signup operation.
   * @param signupDto parameter value
   * @return operation result
   */
  @Override
  public SignupResponseDto signup(SignupDto signupDto) {
    String email = signupDto.getEmail().trim().toLowerCase();
    String role = (signupDto.getRole() == null || signupDto.getRole().isBlank())
        ? "USER"
        : signupDto.getRole().trim();

    if (userDao.existsByEmail(email)) {
      throw new UserAlreadyExistsException("Email already registered");
    }

    String passwordHash = encoder.encode(signupDto.getPassword());

    try {
      userDao.insert(email, passwordHash, role);
      return new SignupResponseDto(true, "Registration successful. Please login.");
    } catch (DuplicateKeyException e) {
      throw new UserAlreadyExistsException("Email already registered");
    }
  }

  /**
   * Performs login operation.
   * @param loginDto parameter value
   * @return operation result
   */
  @Override
  public LoginResponseDto login(LoginDto loginDto) {
    String email = loginDto.getEmail().trim().toLowerCase();
    String password = loginDto.getPassword();
    String role = loginDto.getRole().trim().toUpperCase();

    Optional<User> optionalUser = userDao.findByEmail(email);
    if (optionalUser.isEmpty()) {
      throw new UserNotFoundException("Email not registered");
    }

    User user = optionalUser.get();
    if (!role.equalsIgnoreCase(user.getRole())) {
      throw new UserNotFoundException("Email not registered");
    }

    boolean isValid = encoder.matches(password, user.getPasswordHash());

    if (isValid) {
      return new LoginResponseDto(true, "Login successful");
    }

    return new LoginResponseDto(false, "Password is incorrect");
  }
}
