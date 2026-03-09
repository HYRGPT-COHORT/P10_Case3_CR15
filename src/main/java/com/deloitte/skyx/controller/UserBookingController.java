package com.deloitte.skyx.controller;

import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.skyx.model.BookingView;
import com.deloitte.skyx.model.Ticket;
import com.deloitte.skyx.service.FlightService;

/**
 * Represents the UserBookingController component.
 */
@Controller
public class UserBookingController {

  private final FlightService flightService;

  /**
   * Performs user booking controller operation.
   * @param flightService parameter value
   */
  public UserBookingController(FlightService flightService) {
    this.flightService = flightService;
  }

  /**
   * Performs my bookings operation.
   * @param session parameter value
   * @param model parameter value
   * @return operation result
   */
  @GetMapping("/user/bookings")
  public String myBookings(HttpSession session, Model model) {
    Integer userId = (Integer) session.getAttribute("userId");
    List<BookingView> bookings = flightService.getBookingsForUser(userId);
    model.addAttribute("bookings", bookings);
    return "user/my_bookings";
  }

  /**
   * Performs view ticket operation.
   * @param bookingId parameter value
   * @param session parameter value
   * @param model parameter value
   * @param redirectAttributes parameter value
   * @return operation result
   */
  @GetMapping("/user/bookings/ticket")
  public String viewTicket(@RequestParam("bookingId") Integer bookingId,
                           HttpSession session,
                           Model model,
                           RedirectAttributes redirectAttributes) {
    Integer userId = (Integer) session.getAttribute("userId");
    BookingView booking = flightService.getBookingForUser(userId, bookingId);
    if (booking == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Booking not found");
      return "redirect:/user/bookings";
    }
    List<Ticket> tickets = flightService.getTicketsForBooking(booking.getBookingId());
    model.addAttribute("booking", booking);
    model.addAttribute("tickets", tickets);
    return "user/view_ticket";
  }

  /**
   * Performs cancel ticket operation.
   * @param bookingId parameter value
   * @param session parameter value
   * @param redirectAttributes parameter value
   * @return operation result
   */
  @PostMapping("/user/bookings/cancel")
  public String cancelTicket(@RequestParam("bookingId") Integer bookingId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
    Integer userId = (Integer) session.getAttribute("userId");
    BookingView booking = flightService.getBookingForUser(userId, bookingId);
    if (booking == null) {
      redirectAttributes.addFlashAttribute("errorMsg", "Booking not found");
      return "redirect:/user/bookings";
    }

    if (booking.getJourneyDate() != null && booking.getJourneyDate().isBefore(LocalDate.now())) {
      redirectAttributes.addFlashAttribute("errorMsg", "Past journey tickets cannot be cancelled");
      return "redirect:/user/bookings";
    }

    boolean cancelled = flightService.cancelBooking(userId, bookingId);
    if (cancelled) {
      redirectAttributes.addFlashAttribute("succMsg", "Booking cancelled successfully");
    } else {
      redirectAttributes.addFlashAttribute("errorMsg", "Unable to cancel booking");
    }
    return "redirect:/user/bookings";
  }
}
