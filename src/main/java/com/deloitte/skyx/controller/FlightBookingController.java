package com.deloitte.skyx.controller;

import com.deloitte.skyx.dto.FlightBookingDto;
import com.deloitte.skyx.dto.PassengerDetailDto;
import com.deloitte.skyx.dto.PassengerDto;
import com.deloitte.skyx.model.BookingView;
import com.deloitte.skyx.model.Ticket;
import com.deloitte.skyx.service.FlightService;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Optional;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Represents the FlightBookingController component.
 */
@Controller
public class FlightBookingController {

  private final FlightService flightService;

  /**
   * Performs flight booking controller operation.
   * @param flightService parameter value
   */
  public FlightBookingController(FlightService flightService) {
    this.flightService = flightService;
  }

  /**
   * Performs booking page operation.
   * @param flightNo parameter value
   * @param model parameter value
   * @return operation result
   */
  @GetMapping("/user/flight/booking")
  public String bookingPage(@RequestParam("flightNo") String flightNo, Model model) {
    Optional<com.deloitte.skyx.model.Flight> flightOptional = flightService.getFlightByNo(flightNo);
    if (flightOptional.isEmpty()) {
      model.addAttribute("errorMsg", "Invalid flight selected");
      return "redirect:/home";
    }

    model.addAttribute("flightNo", flightNo);
    model.addAttribute("selectedFlight", flightOptional.get());

    FlightBookingDto bookingDto = new FlightBookingDto();
    bookingDto.setFlightNo(flightNo);
    model.addAttribute("flightBooking", bookingDto);

    return "user/flight_booking"; // resolves to /WEB-INF/views/user/flight_booking.jsp
  }

  /**
   * Performs submit booking operation.
   * @param bookingDto parameter value
   * @param bindingResult parameter value
   * @param model parameter value
   * @param redirectAttributes parameter value
   * @param session parameter value
   * @return operation result
   */
  @PostMapping("/user/flight/booking")
  public String submitBooking(
      @Valid @ModelAttribute("flightBooking") FlightBookingDto bookingDto,
      BindingResult bindingResult,
      Model model,
      RedirectAttributes redirectAttributes,
      HttpSession session) {

    model.addAttribute("flightNo", bookingDto.getFlightNo()); // JSP expects it on POST too
    flightService.getFlightByNo(bookingDto.getFlightNo()).ifPresent(flight -> model.addAttribute("selectedFlight", flight));

    if (bindingResult.hasErrors()) {
      return "user/flight_booking";
    }

    try {
      LocalDate selectedJourneyDate = LocalDate.parse(bookingDto.getJourneyDate());
      if (selectedJourneyDate.isBefore(LocalDate.now())) {
        bindingResult.rejectValue("journeyDate", "journeyDate.past",
            "Past journey date cannot be selected");
        return "user/flight_booking";
      }
    } catch (Exception exception) {
      bindingResult.rejectValue("journeyDate", "journeyDate.invalid",
          "Invalid journey date");
      return "user/flight_booking";
    }

    if (!flightService.hasAvailableSeats(bookingDto.getFlightNo(), bookingDto.getPassengers())) {
      bindingResult.rejectValue("passengers", "seats.insufficient",
          "Not enough seats available");
      return "user/flight_booking";
    }

    session.setAttribute("bookingDraft", bookingDto);
    return "redirect:/user/passenger/add";
  }

  /**
   * Performs add passenger page operation.
   * @param session parameter value
   * @param model parameter value
   * @param redirectAttributes parameter value
   * @return operation result
   */
  @GetMapping("/user/passenger/add")
  public String addPassengerPage(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
    FlightBookingDto bookingDraft = (FlightBookingDto) session.getAttribute("bookingDraft");
    if (bookingDraft == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Please select a flight and booking details first");
      return "redirect:/home";
    }

    model.addAttribute("bookingDraft", bookingDraft);
    PassengerDto passengerDto = new PassengerDto();
    passengerDto.setPassengers(new ArrayList<>());
    for (int index = 0; index < bookingDraft.getPassengers(); index++) {
      passengerDto.getPassengers().add(new PassengerDetailDto());
    }
    model.addAttribute("passengerForm", passengerDto);
    return "user/add_passenger";
  }

  /**
   * Performs complete booking operation.
   * @param passengerDto parameter value
   * @param bindingResult parameter value
   * @param session parameter value
   * @param model parameter value
   * @param redirectAttributes parameter value
   * @return operation result
   */
  @PostMapping("/user/passenger/add")
  public String completeBooking(@Valid @ModelAttribute("passengerForm") PassengerDto passengerDto,
                                BindingResult bindingResult,
                                HttpSession session,
                                Model model,
                                RedirectAttributes redirectAttributes) {
    FlightBookingDto bookingDraft = (FlightBookingDto) session.getAttribute("bookingDraft");
    if (bookingDraft == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Session expired. Please start booking again.");
      return "redirect:/home";
    }

    model.addAttribute("bookingDraft", bookingDraft);
    if (passengerDto.getPassengers() == null || passengerDto.getPassengers().size() != bookingDraft.getPassengers()) {
      bindingResult.reject("passengers.count", "Please provide details for all selected passengers");
    }

    if (bindingResult.hasErrors()) {
      return "user/add_passenger";
    }

    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Please login again.");
      return "redirect:/user/login";
    }

    try {
      com.deloitte.skyx.model.Booking booking = flightService.confirmBooking(userId, bookingDraft, passengerDto);
      session.removeAttribute("bookingDraft");
      redirectAttributes.addAttribute("bookingId", booking.getBookingId());
      return "redirect:/user/booking/confirmation";
    } catch (Exception exception) {
      model.addAttribute("errorMsg", "Unable to complete booking. Please verify passenger details and try again.");
      return "user/add_passenger";
    }
  }

  /**
   * Performs booking confirmation operation.
   * @param bookingId parameter value
   * @param session parameter value
   * @param model parameter value
   * @param redirectAttributes parameter value
   * @return operation result
   */
  @GetMapping("/user/booking/confirmation")
  public String bookingConfirmation(@RequestParam("bookingId") Integer bookingId,
                                    HttpSession session,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
    Integer userId = (Integer) session.getAttribute("userId");
    BookingView booking = flightService.getBookingForUser(userId, bookingId);
    if (booking == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Booking confirmation not found");
      return "redirect:/user/bookings";
    }

    model.addAttribute("booking", booking);
    List<Ticket> tickets = flightService.getTicketsForBooking(bookingId);
    model.addAttribute("tickets", tickets);
    return "user/booking_confirmation";
  }
}
