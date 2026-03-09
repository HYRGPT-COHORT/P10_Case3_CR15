package com.deloitte.skyx.controller;

import com.deloitte.skyx.dto.SignupDto;
import com.deloitte.skyx.dto.SignupResponseDto;
import com.deloitte.skyx.service.AuthService;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Handles user registration flow.
 */
@Controller
public class AuthController {

  private final AuthService authService;

  /**
   * Performs auth controller operation.
   * @param authService parameter value
   */
  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  /**
   * Shows signup page with an empty form object.
   */
  @GetMapping("/user/signup")
  public String signupPage(Model model) {
    model.addAttribute("signupForm", new SignupDto());
    return "auth/signup";
  }

  /**
   * Validates and creates a new user account.
   */
  @PostMapping("/user/signup")
  public String doSignup(@Valid @ModelAttribute("signupForm") SignupDto signupDto,
                         BindingResult bindingResult,
                         HttpSession session) {

    if (bindingResult.hasErrors()) {
      return "auth/signup";
    }

    SignupResponseDto signupResponseDto = authService.signup(signupDto);
    session.setAttribute("succMsg", signupResponseDto.getMessage());
    return "redirect:/user/login";
  }
}
