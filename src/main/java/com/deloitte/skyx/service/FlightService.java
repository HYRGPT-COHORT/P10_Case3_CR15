package com.deloitte.skyx.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.skyx.dto.FlightBookingDto;
import com.deloitte.skyx.dto.PassengerDto;
import com.deloitte.skyx.model.Booking;
import com.deloitte.skyx.model.BookingView;
import com.deloitte.skyx.model.Flight;
import com.deloitte.skyx.model.Ticket;

/**
 * Business operations for flight discovery, booking and ticket lifecycle.
 */
public interface FlightService {
  /**
   * Performs get all flights operation.
   * @return operation result
   */
  List<Flight> getAllFlights();
  /**
   * Performs create flight operation.
   * @param flight parameter value
   * @return operation result
   */
  Flight createFlight(Flight flight);
  /**
   * Performs search flights operation.
   * @param source parameter value
   * @param destination parameter value
   * @return operation result
   */
  List<Flight> searchFlights(String source, String destination);
  /**
   * Performs get flight by no operation.
   * @param flightNo parameter value
   * @return operation result
   */
  Optional<Flight> getFlightByNo(String flightNo);
  /**
   * Performs has available seats operation.
   * @param flightNo parameter value
   * @param passengers parameter value
   * @return operation result
   */
  boolean hasAvailableSeats(String flightNo, int passengers);
  /**
   * Performs book flight operation.
   * @param userId parameter value
   * @param bookingDto parameter value
   * @return operation result
   */
  Booking bookFlight(int userId, FlightBookingDto bookingDto);
  /**
   * Performs confirm booking operation.
   * @param userId parameter value
   * @param bookingDto parameter value
   * @param passengerDto parameter value
   * @return operation result
   */
  Booking confirmBooking(int userId, FlightBookingDto bookingDto, PassengerDto passengerDto);
  /**
   * Performs get all bookings for admin operation.
   * @return operation result
   */
  List<BookingView> getAllBookingsForAdmin();
  /**
   * Performs get bookings for user operation.
   * @param userId parameter value
   * @return operation result
   */
  List<BookingView> getBookingsForUser(Integer userId);
  /**
   * Performs get booking for user operation.
   * @param userId parameter value
   * @param bookingId parameter value
   * @return operation result
   */
  BookingView getBookingForUser(Integer userId, Integer bookingId);
  /**
   * Performs get tickets for booking operation.
   * @param bookingId parameter value
   * @return operation result
   */
  List<Ticket> getTicketsForBooking(Integer bookingId);
  /**
   * Performs cancel booking operation.
   * @param userId parameter value
   * @param bookingId parameter value
   * @return operation result
   */
  boolean cancelBooking(Integer userId, Integer bookingId);
}
