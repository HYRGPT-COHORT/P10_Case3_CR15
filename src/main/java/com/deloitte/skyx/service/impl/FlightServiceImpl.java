package com.deloitte.skyx.service.impl;

import com.deloitte.skyx.dao.BookingDao;
import com.deloitte.skyx.dao.FlightDao;
import com.deloitte.skyx.dao.TicketDao;
import com.deloitte.skyx.dto.FlightBookingDto;
import com.deloitte.skyx.dto.PassengerDto;
import com.deloitte.skyx.exception.FlightNotFoundException;
import com.deloitte.skyx.model.Booking;
import com.deloitte.skyx.model.BookingView;
import com.deloitte.skyx.model.Flight;
import com.deloitte.skyx.model.Ticket;
import com.deloitte.skyx.service.FlightService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Coordinates DAO calls for flight search, booking confirmation and cancellation.
 */
@Service
public class FlightServiceImpl implements FlightService {

  private final FlightDao flightDao;
  private final BookingDao bookingDao;
  private final TicketDao ticketDao;

  /**
   * Performs flight service impl operation.
   * @param flightDao parameter value
   * @param bookingDao parameter value
   * @param ticketDao parameter value
   */
  public FlightServiceImpl(FlightDao flightDao, BookingDao bookingDao, TicketDao ticketDao) {
    this.flightDao = flightDao;
    this.bookingDao = bookingDao;
    this.ticketDao = ticketDao;
  }

  /**
   * Performs get all flights operation.
   * @return operation result
   */
  @Transactional(readOnly = true)
  public List<Flight> getAllFlights() {
    return flightDao.findAll();
  }

  /**
   * Performs create flight operation.
   * @param flight parameter value
   * @return operation result
   */
  @Transactional
  public Flight createFlight(Flight flight) {
    if (flight == null) {
      throw new IllegalArgumentException("Flight is required");
    }
    return flightDao.save(flight);
  }

  /**
   * Performs search flights operation.
   * @param source parameter value
   * @param destination parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public List<Flight> searchFlights(String source, String destination) {
    if (source == null || destination == null || source.isBlank() || destination.isBlank()) {
      return List.of();
    }
    return flightDao.searchFlights(source.trim(), destination.trim());
  }

  /**
   * Performs get flight by no operation.
   * @param flightNo parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public Optional<Flight> getFlightByNo(String flightNo) {
    return flightDao.findByFlightNo(flightNo);
  }

  /**
   * Performs has available seats operation.
   * @param flightNo parameter value
   * @param passengers parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public boolean hasAvailableSeats(String flightNo, int passengers) {
    Optional<Flight> flight = flightDao.findByFlightNo(flightNo);
    return flight.isPresent() && flight.get().getSeats() >= passengers;
  }

  /**
   * Performs book flight operation.
   * @param userId parameter value
   * @param bookingDto parameter value
   * @return operation result
   */
  @Transactional
  public Booking bookFlight(int userId, FlightBookingDto bookingDto) {
    if (bookingDto == null) {
      throw new IllegalArgumentException("Booking details are required");
    }

    Flight flight = flightDao.findByFlightNo(bookingDto.getFlightNo())
      .orElseThrow(() -> new FlightNotFoundException("Flight not found"));

    LocalDate journeyDate;
    try {
      journeyDate = LocalDate.parse(bookingDto.getJourneyDate());
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid journey date (use yyyy-MM-dd)");
    }

    if (journeyDate.isBefore(LocalDate.now())) {
      throw new IllegalArgumentException("Past journey date cannot be selected");
    }

    int passengers = bookingDto.getPassengers();
    if (passengers < 1) {
      throw new IllegalArgumentException("Passengers must be at least 1");
    }

    if (flight.getSeats() < passengers) {
      throw new IllegalArgumentException("Not enough seats available");
    }

    BigDecimal totalAmount = flight.getFare().multiply(BigDecimal.valueOf(passengers));

    flight.setSeats(flight.getSeats() - passengers);
    flightDao.save(flight);

    Booking booking = new Booking();
    booking.setUserId(userId);
    booking.setFlightId(flight.getFlightId());
    booking.setBookingDate(LocalDate.now());
    booking.setJourneyDate(journeyDate);
    booking.setTotalAmount(totalAmount);
    booking.setStatus("CONFIRMED");
    booking.setPassengerCount(passengers);

    return bookingDao.save(booking);
  }

  /**
   * Performs confirm booking operation.
   * @param userId parameter value
   * @param bookingDto parameter value
   * @param passengerDto parameter value
   * @return operation result
   */
  @Transactional
  public Booking confirmBooking(int userId, FlightBookingDto bookingDto, PassengerDto passengerDto) {
    if (passengerDto == null || passengerDto.getPassengers() == null || passengerDto.getPassengers().isEmpty()) {
      throw new IllegalArgumentException("Passenger details are required");
    }
    if (passengerDto.getPassengers().size() != bookingDto.getPassengers()) {
      throw new IllegalArgumentException("Please provide details for all selected passengers");
    }

    Booking booking = bookFlight(userId, bookingDto);
    BigDecimal farePerPassenger = bookingDao.findFareByBookingId(booking.getBookingId());

    ticketDao.createTicketsForBooking(
        booking.getBookingId(),
        passengerDto.getPassengers(),
        farePerPassenger,
        booking.getJourneyDate()
    );

    return booking;
  }

  /**
   * Performs get all bookings for admin operation.
   * @return operation result
   */
  @Transactional(readOnly = true)
  public List<BookingView> getAllBookingsForAdmin() {
    return bookingDao.findDetailedAll();
  }

  /**
   * Performs get bookings for user operation.
   * @param userId parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public List<BookingView> getBookingsForUser(Integer userId) {
    if (userId == null) {
      return List.of();
    }
    return bookingDao.findDetailedByUserId(userId);
  }

  /**
   * Performs get booking for user operation.
   * @param userId parameter value
   * @param bookingId parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public BookingView getBookingForUser(Integer userId, Integer bookingId) {
    if (userId == null || bookingId == null) {
      return null;
    }
    return bookingDao.findDetailedByUserId(userId).stream()
        .filter(b -> bookingId.equals(b.getBookingId()))
        .findFirst()
        .orElse(null);
  }

  /**
   * Performs get tickets for booking operation.
   * @param bookingId parameter value
   * @return operation result
   */
  @Transactional(readOnly = true)
  public List<Ticket> getTicketsForBooking(Integer bookingId) {
    if (bookingId == null) {
      return List.of();
    }
    return ticketDao.findByBookingId(bookingId);
  }

  /**
   * Performs cancel booking operation.
   * @param userId parameter value
   * @param bookingId parameter value
   * @return operation result
   */
  @Transactional
  public boolean cancelBooking(Integer userId, Integer bookingId) {
    if (userId == null || bookingId == null) {
      return false;
    }

    Optional<Booking> bookingOptional = bookingDao.findByIdAndUserId(bookingId, userId);
    if (bookingOptional.isEmpty()) {
      return false;
    }

    Booking booking = bookingOptional.get();
    if (!"CONFIRMED".equalsIgnoreCase(booking.getStatus())) {
      return false;
    }

    if (booking.getJourneyDate() != null && booking.getJourneyDate().isBefore(LocalDate.now())) {
      return false;
    }

    int seatsToRelease = ticketDao.countConfirmedByBookingId(bookingId);

    boolean cancelled = bookingDao.cancelBooking(bookingId, userId);
    if (!cancelled) {
      return false;
    }

    ticketDao.cancelTickets(bookingId);

    if (seatsToRelease <= 0) {
      seatsToRelease = booking.getPassengerCount() > 0 ? booking.getPassengerCount() : 1;
    }
    flightDao.incrementSeats(booking.getFlightId(), seatsToRelease);
    return true;
  }
}
