package com.deloitte.skyx.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deloitte.skyx.dao.BookingDao;
import com.deloitte.skyx.dao.FlightDao;
import com.deloitte.skyx.dao.TicketDao;
import com.deloitte.skyx.dto.FlightBookingDto;
import com.deloitte.skyx.model.Booking;
import com.deloitte.skyx.model.Flight;

@ExtendWith(MockitoExtension.class)
class FlightServiceImplTest {

  @Mock
  private FlightDao flightDao;

  @Mock
  private BookingDao bookingDao;

  @Mock
  private TicketDao ticketDao;

  private FlightServiceImpl flightService;

  @BeforeEach
  void setUp() {
    flightService = new FlightServiceImpl(flightDao, bookingDao, ticketDao);
  }
//test verifies that is a user tries to book a flight with a journey date in past the service should reject it
  @Test
  void bookFlight_WhenJourneyDateInPast_ShouldThrowValidationError() {
    Flight flight = new Flight();
    flight.setFlightId(10);
    flight.setFlightNo("SKY-101");
    flight.setFare(BigDecimal.valueOf(1200));
    flight.setSeats(10);

    when(flightDao.findByFlightNo("SKY-101")).thenReturn(Optional.of(flight));

    FlightBookingDto bookingDto = new FlightBookingDto();
    bookingDto.setFlightNo("SKY-101");
    bookingDto.setJourneyDate(LocalDate.now().minusDays(1).toString());
    bookingDto.setPassengers(2);

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> flightService.bookFlight(1, bookingDto));

    assertEquals("Past journey date cannot be selected", exception.getMessage());
    verify(bookingDao, never()).save(org.mockito.ArgumentMatchers.any());
  }
//test for if a booking journey already in past cancellation should not happen
  @Test
  void cancelBooking_WhenJourneyDateInPast_ShouldReturnFalseWithoutCancelling() {
    Booking booking = new Booking();
    booking.setBookingId(100);
    booking.setUserId(1);
    booking.setFlightId(10);
    booking.setStatus("CONFIRMED");
    booking.setJourneyDate(LocalDate.now().minusDays(2));

    when(bookingDao.findByIdAndUserId(100, 1)).thenReturn(Optional.of(booking));

    boolean cancelled = flightService.cancelBooking(1, 100);

    assertFalse(cancelled);
    verify(bookingDao, never()).cancelBooking(100, 1);
    verify(ticketDao, never()).cancelTickets(100);
    verify(flightDao, never()).incrementSeats(org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyInt());
  }
//test for if a booking is in future and confirmed  cancellation should succeed and resources should be updated
  @Test
  void cancelBooking_WhenFutureConfirmedBooking_ShouldCancelAndReleaseSeats() {
    Booking booking = new Booking();
    booking.setBookingId(101);
    booking.setUserId(1);
    booking.setFlightId(20);
    booking.setStatus("CONFIRMED");
    booking.setJourneyDate(LocalDate.now().plusDays(3));
    booking.setPassengerCount(3);

    when(bookingDao.findByIdAndUserId(101, 1)).thenReturn(Optional.of(booking));
    when(ticketDao.countConfirmedByBookingId(101)).thenReturn(3);
    when(bookingDao.cancelBooking(101, 1)).thenReturn(true);

    boolean cancelled = flightService.cancelBooking(1, 101);

    assertTrue(cancelled);
    verify(ticketDao).cancelTickets(101);
    verify(flightDao).incrementSeats(20, 3);
  }
}
