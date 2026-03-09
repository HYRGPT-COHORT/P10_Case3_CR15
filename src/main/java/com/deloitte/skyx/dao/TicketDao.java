package com.deloitte.skyx.dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.deloitte.skyx.model.Ticket;
import com.deloitte.skyx.dto.PassengerDetailDto;

/**
 * Defines the contract for TicketDao operations.
 */
public interface TicketDao {
  /**
   * Performs create tickets for booking operation.
   * @param bookingId parameter value
   * @param passengers parameter value
   * @param farePerPassenger parameter value
   * @param journeyDate parameter value
   */
  void createTicketsForBooking(Integer bookingId,
                               List<PassengerDetailDto> passengers,
                               BigDecimal farePerPassenger,
                               LocalDate journeyDate);
  /**
   * Performs find by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  List<Ticket> findByBookingId(Integer bookingId);
  /**
   * Performs count confirmed by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  int countConfirmedByBookingId(Integer bookingId);
  /**
   * Performs cancel tickets operation.
   * @param bookingId parameter value
   */
  void cancelTickets(Integer bookingId);
}
