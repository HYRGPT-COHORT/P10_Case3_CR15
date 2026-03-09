package com.deloitte.skyx.service.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.deloitte.skyx.dao.UserDao;
import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.LoginResponseDto;
import com.deloitte.skyx.exception.UserNotFoundException;
import com.deloitte.skyx.model.User;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

  @Mock
  private UserDao userDao;

  private AuthServiceImpl authService;

  @BeforeEach
  void setUp() {
    authService = new AuthServiceImpl(userDao);
  }
//test for login when email not found should return email not registered message
  @Test
  void login_WhenEmailNotFound_ShouldReturnEmailNotRegisteredMessage() {
    LoginDto loginDto = loginDto("missing@example.com", "secret123", "USER");
    when(userDao.findByEmail("missing@example.com")).thenReturn(Optional.empty());

    UserNotFoundException exception = assertThrows(UserNotFoundException.class,
        () -> authService.login(loginDto));

    assertEquals("Email not registered", exception.getMessage());
  }
//test for incorrect password
  @Test
  void login_WhenPasswordIncorrect_ShouldReturnPasswordIncorrectMessage() {
    User user = new User();
    user.setEmail("user@example.com");
    user.setRole("USER");
    user.setPasswordHash(new BCryptPasswordEncoder().encode("right-password"));

    when(userDao.findByEmail("user@example.com")).thenReturn(Optional.of(user));

    LoginResponseDto response = authService.login(loginDto("user@example.com", "wrong-password", "USER"));

    assertFalse(response.isSuccess());
    assertEquals("Password is incorrect", response.getMessage());
  }
//test for when role mismatch
  @Test
  void login_WhenRoleMismatch_ShouldReturnEmailNotRegisteredMessage() {
    User user = new User();
    user.setEmail("user@example.com");
    user.setRole("USER");
    user.setPasswordHash(new BCryptPasswordEncoder().encode("secret123"));

    when(userDao.findByEmail("user@example.com")).thenReturn(Optional.of(user));

    UserNotFoundException exception = assertThrows(UserNotFoundException.class,
        () -> authService.login(loginDto("user@example.com", "secret123", "ADMIN")));

    assertEquals("Email not registered", exception.getMessage());
  }
//test for valid credentials
  @Test
  void login_WhenCredentialsAreValid_ShouldReturnSuccess() {
    User user = new User();
    user.setEmail("user@example.com");
    user.setRole("USER");
    user.setPasswordHash(new BCryptPasswordEncoder().encode("secret123"));

    when(userDao.findByEmail("user@example.com")).thenReturn(Optional.of(user));

    LoginResponseDto response = authService.login(loginDto("user@example.com", "secret123", "USER"));

    assertTrue(response.isSuccess());
    assertEquals("Login successful", response.getMessage());
  }

  private LoginDto loginDto(String email, String password, String role) {
    LoginDto dto = new LoginDto();
    dto.setEmail(email);
    dto.setPassword(password);
    dto.setRole(role);
    return dto;
  }
}
