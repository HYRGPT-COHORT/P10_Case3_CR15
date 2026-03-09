package com.deloitte.skyx.controller;

import com.deloitte.skyx.model.Flight;
import com.deloitte.skyx.model.BookingView;
import com.deloitte.skyx.service.FlightService;
import com.deloitte.skyx.dto.UpcomingJourneySummaryDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Represents the AdminFlightController component.
 */
@Controller
@RequestMapping("/admin")
public class AdminFlightController {

  private final FlightService flightService;

  /**
   * Performs admin flight controller operation.
   * @param flightService parameter value
   */
  public AdminFlightController(FlightService flightService) {
    this.flightService = flightService;
  }

  // Admin dashboard JSP
  /**
   * Performs dashboard operation.
   * @return operation result
   */
  @GetMapping("/dashboard")
  public String dashboard() {
    // JSP path example: /WEB-INF/views/admin/dashboard.jsp
    return "admin/dashboard";
  }

  // Add Flight page (DTO)
  /**
   * Performs add flight page operation.
   * @param model parameter value
   * @return operation result
   */
  @GetMapping("/flights/add")
  public String addFlightPage(Model model) {
    model.addAttribute("flight", new Flight());
    return "admin/addflight";
  }

  // Handle Add Flight submit
  /**
   * Performs add flight operation.
   * @param flight parameter value
   * @param bindingResult parameter value
   * @param model parameter value
   * @param session parameter value
   * @return operation result
   */
  @PostMapping("/flights/add")
  public String addFlight(
      @Valid @ModelAttribute("flight") Flight flight,
      BindingResult bindingResult,
      Model model,
      HttpSession session
  ) {
    if (bindingResult.hasErrors()) {
      return "admin/addflight";
    }

    try {
      flightService.createFlight(flight);
      session.setAttribute("succMsg", "Flight added successfully.");
      return "redirect:/admin/flights";
    } catch (DataAccessException e) {
      model.addAttribute("errorMsg", "Unable to add flight. Flight number may already exist.");
      return "admin/addflight";
    }
  }

  // View Flights page
  /**
   * Performs view flights operation.
   * @param model parameter value
   * @return operation result
   */
  @GetMapping("/flights")
  public String viewFlights(Model model) {
    model.addAttribute("flights", flightService.getAllFlights());

    List<BookingView> journeys = flightService.getAllBookingsForAdmin();
    model.addAttribute("journeys", journeys);

    LocalDate today = LocalDate.now();
    Map<String, UpcomingJourneySummaryDto> summaryMap = new LinkedHashMap<>();

    for (BookingView journey : journeys) {
      if (journey.getJourneyDate() == null || journey.getJourneyDate().isBefore(today)) {
        continue;
      }
      if (!"CONFIRMED".equalsIgnoreCase(journey.getStatus())) {
        continue;
      }

      String key = journey.getFlightNo() + "::" + journey.getJourneyDate();
      UpcomingJourneySummaryDto summary = summaryMap.computeIfAbsent(key, ignored -> {
        UpcomingJourneySummaryDto dto = new UpcomingJourneySummaryDto();
        dto.setFlightNo(journey.getFlightNo());
        dto.setJourneyDate(journey.getJourneyDate());
        dto.setTotalPassengers(0);
        dto.setTotalBookings(0);
        dto.setTotalRevenue(BigDecimal.ZERO);
        dto.setDaysUntilJourney(ChronoUnit.DAYS.between(today, journey.getJourneyDate()));
        return dto;
      });

      summary.setTotalBookings(summary.getTotalBookings() + 1);
      summary.setTotalPassengers(summary.getTotalPassengers() + Math.max(journey.getPassengerCount(), 0));
      summary.setTotalRevenue(summary.getTotalRevenue().add(journey.getTotalAmount() == null ? BigDecimal.ZERO : journey.getTotalAmount()));
    }

    List<UpcomingJourneySummaryDto> upcomingJourneySummaries = new ArrayList<>(summaryMap.values());
    upcomingJourneySummaries.sort(Comparator
        .comparing(UpcomingJourneySummaryDto::getJourneyDate)
        .thenComparing(UpcomingJourneySummaryDto::getFlightNo));

    model.addAttribute("upcomingJourneySummaries", upcomingJourneySummaries);
    return "admin/viewflights";
  }
}
