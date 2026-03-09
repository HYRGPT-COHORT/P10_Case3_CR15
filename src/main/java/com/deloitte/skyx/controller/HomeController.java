package com.deloitte.skyx.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.deloitte.skyx.model.Flight;
import com.deloitte.skyx.service.FlightService;

/**
 * Represents the HomeController component.
 */
@Controller
public class HomeController {

  private final FlightService flightService;

  /**
   * Performs home controller operation.
   * @param flightService parameter value
   */
  public HomeController(FlightService flightService) {
    this.flightService = flightService;
  }

  /**
   * Performs home operation.
   * @param from parameter value
   * @param to parameter value
   * @param model parameter value
   * @param session parameter value
   * @return operation result
   */
  @GetMapping({"/", "/home"})
  public String home(@RequestParam(value = "from", required = false) String from,
                     @RequestParam(value = "to", required = false) String to,
                     Model model,
                     HttpSession session) {
    if (from != null && to != null && !from.isBlank() && !to.isBlank()) {
      List<Flight> flights = flightService.searchFlights(from, to);
      model.addAttribute("flights", flights);
      model.addAttribute("from", from);
      model.addAttribute("to", to);
    }

    Object hideUserActions = session.getAttribute("hideUserActions");
    if (hideUserActions != null) {
      model.addAttribute("hideUserActions", hideUserActions);
      session.removeAttribute("hideUserActions");
    }

    return "home";
  }
}
