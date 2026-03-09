package com.deloitte.skyx.controller;

import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.LoginResponseDto;
import com.deloitte.skyx.service.AuthService;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Represents the AdminController component.
 */
@Controller
public class AdminController {

  private final AuthService authService;

  /**
   * Performs admin controller operation.
   * @param authService parameter value
   */
  public AdminController(AuthService authService) {
    this.authService = authService;
  }
  
  /**
   * 
   * @param logout
   * @param model
   * @return
   */
  @GetMapping("/admin/login")
  public String loginPage(@RequestParam(value = "logout", required = false) String logout,
                          Model model) {
    LoginDto loginDto = new LoginDto();
    loginDto.setRole("ADMIN");
    model.addAttribute("loginForm", loginDto);
    if (logout != null) {
      model.addAttribute("succMsg", "Logged out successfully");
    }
    return "auth/login";
  }

  /**
   * Performs do login operation.
   * @param loginDto parameter value
   * @param session parameter value
   * @return operation result
   */
  @PostMapping("/admin/login")
  public String doLogin(@ModelAttribute("loginForm") LoginDto loginDto,
                        HttpSession session) {

    LoginDto adminLoginDto = new LoginDto();
    adminLoginDto.setEmail(loginDto.getEmail());
    adminLoginDto.setPassword(loginDto.getPassword());
    adminLoginDto.setRole("ADMIN");

    LoginResponseDto loginResponseDto = authService.login(adminLoginDto);

    if (loginResponseDto.isSuccess()) {
      session.setAttribute("succMsg", "Admin login successful");
      session.setAttribute("userRole", "ADMIN");
      session.setAttribute("adminEmail", loginDto.getEmail());
      return "redirect:/admin/dashboard";
    }

    session.setAttribute("errorMsg", loginResponseDto.getMessage());
    return "redirect:/admin/login";
  }

  /**
   * Performs logout operation.
   * @param session parameter value
   * @return operation result
   */
  @GetMapping("/admin/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/admin/login?logout=true";
  }
}
