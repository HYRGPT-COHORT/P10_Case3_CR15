package com.deloitte.skyx.dao.impl;

import com.deloitte.skyx.dao.TicketDao;
import com.deloitte.skyx.dto.PassengerDetailDto;
import com.deloitte.skyx.model.Ticket;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 * Represents the TicketDaoImpl component.
 */
@Repository
public class TicketDaoImpl implements TicketDao {

  private final JdbcTemplate jdbc;
  private final Environment environment;
  private final String maxPnrQuery;
  private final String createTicketQuery;
  private final String findByBookingIdQuery;
  private final String countConfirmedByBookingIdQuery;
  private final String cancelTicketsQuery;

  /**
   * Performs ticket dao impl operation.
   * @param jdbc parameter value
   * @param environment parameter value
   */
  public TicketDaoImpl(JdbcTemplate jdbc, Environment environment) {
    this.jdbc = jdbc;
    this.environment = environment;
    this.maxPnrQuery = requiredProperty("query.ticket.maxPnr");
    this.createTicketQuery = requiredProperty("query.ticket.create");
    this.findByBookingIdQuery = requiredProperty("query.ticket.findByBookingId");
    this.countConfirmedByBookingIdQuery = requiredProperty("query.ticket.countConfirmedByBookingId");
    this.cancelTicketsQuery = requiredProperty("query.ticket.cancel");
  }

  /**
   * Performs create tickets for booking operation.
   * @param bookingId parameter value
   * @param passengers parameter value
   * @param farePerPassenger parameter value
   * @param journeyDate parameter value
   */
  @Override
  public void createTicketsForBooking(Integer bookingId,
                                      List<PassengerDetailDto> passengers,
                                      BigDecimal farePerPassenger,
                                      LocalDate journeyDate) {
    Integer maxPnr = jdbc.queryForObject(maxPnrQuery, Integer.class);
    int nextPnr = maxPnr == null ? 1 : maxPnr + 1;

    for (PassengerDetailDto passenger : passengers) {

      jdbc.update(
          createTicketQuery,
          nextPnr,
          bookingId,
          passenger.getPassengerName(),
          passenger.getPassengerAge(),
          passenger.getPassengerGender(),
          farePerPassenger,
          Date.valueOf(journeyDate)
      );
      nextPnr++;
    }
  }

  /**
   * Performs find by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  @Override
  public List<Ticket> findByBookingId(Integer bookingId) {
    return jdbc.query(
        findByBookingIdQuery,
        (rs, rowNum) -> {
          Ticket ticket = new Ticket();
          ticket.setPnrNo(rs.getInt("pnr_no"));
          ticket.setBookingId(rs.getInt("booking_id"));
          ticket.setPassengerName(rs.getString("passenger_name"));
          ticket.setPassengerAge(rs.getInt("passenger_age"));
          ticket.setPassengerGender(rs.getString("passenger_gender"));
          ticket.setFare(rs.getBigDecimal("fare"));
          ticket.setJourneyDate(rs.getDate("journey_date").toLocalDate());
          ticket.setStatus(rs.getString("status"));
          return ticket;
        },
        bookingId
    );
  }

  /**
   * Performs count confirmed by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  @Override
  public int countConfirmedByBookingId(Integer bookingId) {
    Integer count = jdbc.queryForObject(
        countConfirmedByBookingIdQuery,
        Integer.class,
        bookingId
    );
    return count == null ? 0 : count;
  }

  /**
   * Performs cancel tickets operation.
   * @param bookingId parameter value
   */
  @Override
  public void cancelTickets(Integer bookingId) {
    jdbc.update(
        cancelTicketsQuery,
        bookingId
    );
  }

  /**
   * Performs required property operation.
   * @param key parameter value
   * @return operation result
   */
  private String requiredProperty(String key) {
    String value = environment.getProperty(key);
    if (value == null || value.isBlank()) {
      throw new IllegalStateException("Missing required property: " + key);
    }
    return value;
  }
}
