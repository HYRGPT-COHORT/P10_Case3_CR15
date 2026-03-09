package com.deloitte.skyx.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.LoginResponseDto;
import com.deloitte.skyx.dao.UserDao;
import com.deloitte.skyx.exception.UserNotFoundException;
import com.deloitte.skyx.service.AuthService;

import javax.validation.Valid; // Spring Boot 2 / Spring 5
// import jakarta.validation.Valid; // Spring Boot 3 / Spring 6

/**
 * Handles user/admin login and logout operations.
 */
@Controller
public class UserLoginController {

  private final AuthService authService;
  private final UserDao userDao;

  /**
   * Performs user login controller operation.
   * @param authService parameter value
   * @param userDao parameter value
   */
  public UserLoginController(AuthService authService, UserDao userDao) {
    this.authService = authService;
    this.userDao = userDao;
  }

  /**
   * Renders login page and optional logout success message.
   */
  @GetMapping("/user/login")
  public String loginPage(@RequestParam(value = "logout", required = false) String logout,
                          Model model) {
    model.addAttribute("loginForm", new LoginDto());
    if (logout != null) {
      model.addAttribute("succMsg", "Logged out successfully");
    }
    return "auth/login";
  }

  /**
   * Validates login form and creates an authenticated user session.
   */
  @PostMapping("/user/login")
  public String doLogin(@Valid @ModelAttribute("loginForm") LoginDto loginDto,
                        BindingResult bindingResult,
                        HttpSession session,
                        Model model) {

    if (bindingResult.hasErrors()) {
      return "auth/login"; // show validation error messages
    }

    LoginResponseDto loginResponseDto = authService.login(loginDto);

    if (loginResponseDto.isSuccess()) {
      session.setAttribute("succMsg", loginResponseDto.getMessage());
      session.setAttribute("userRole", loginDto.getRole());
      session.setAttribute("userEmail", loginDto.getEmail());
      com.deloitte.skyx.model.User loggedInUser = userDao.findByEmail(loginDto.getEmail())
          .orElseThrow(() -> new UserNotFoundException("Email not registered"));
      if (loggedInUser.getId() != null) {
        session.setAttribute("userId", loggedInUser.getId().intValue());
      }
      if ("ADMIN".equalsIgnoreCase(loginDto.getRole())) {
        session.setAttribute("adminEmail", loginDto.getEmail());
        return "redirect:/admin/dashboard";
      }
      return "redirect:/home";
    }

    model.addAttribute("errorMsg", loginResponseDto.getMessage());
    return "auth/login";
  }

  /**
   * Clears session and redirects user to login page.
   */
  @GetMapping("/user/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/user/login?logout=true";
  }
}
