package com.deloitte.skyx.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Represents the UserDashboardController component.
 */
@Controller
public class UserDashboardController {

  /**
   * Performs dashboard operation.
   * @return operation result
   */
  @GetMapping("/user/dashboard")
  public String dashboard() {
    return "user/dashboard";
  }

  /**
   * Performs search flights operation.
   * @param session parameter value
   * @return operation result
   */
  @GetMapping("/user/flights/search")
  public String searchFlights(HttpSession session) {
    session.setAttribute("hideUserActions", Boolean.TRUE);
    return "redirect:/home";
  }
}
