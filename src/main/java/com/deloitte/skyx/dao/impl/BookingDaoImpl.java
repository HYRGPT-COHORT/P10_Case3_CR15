package com.deloitte.skyx.dao.impl;

import com.deloitte.skyx.dao.BookingDao;
import com.deloitte.skyx.model.Booking;
import com.deloitte.skyx.model.BookingView;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

/**
 * Represents the BookingDaoImpl component.
 */
@Repository
public class BookingDaoImpl implements BookingDao {

  private final JdbcTemplate jdbc;
  private final Environment environment;
  private final String colFlightNo;
  private final String colSource;
  private final String colDestination;
  private final String colFare;
  private final String saveQuery;
  private final String findByUserIdQuery;
  private final String findDetailedByUserIdQueryTemplate;
  private final String findDetailedAllQueryTemplate;
  private final String findByIdAndUserIdQuery;
  private final String cancelBookingQuery;
  private final String findFareByBookingIdQueryTemplate;
  private final String columnExistsQuery;

  /**
   * Performs booking dao impl operation.
   * @param jdbc parameter value
   * @param environment parameter value
   */
  public BookingDaoImpl(JdbcTemplate jdbc, Environment environment) {
    this.jdbc = jdbc;
    this.environment = environment;
    this.saveQuery = requiredProperty("query.booking.save");
    this.findByUserIdQuery = requiredProperty("query.booking.findByUserId");
    this.findDetailedByUserIdQueryTemplate = requiredProperty("query.booking.findDetailedByUserId");
    this.findDetailedAllQueryTemplate = requiredProperty("query.booking.findDetailedAll");
    this.findByIdAndUserIdQuery = requiredProperty("query.booking.findByIdAndUserId");
    this.cancelBookingQuery = requiredProperty("query.booking.cancel");
    this.findFareByBookingIdQueryTemplate = requiredProperty("query.booking.findFareByBookingId");
    this.columnExistsQuery = requiredProperty("query.common.columnExists");
    this.colFlightNo = resolveRequiredFlightColumn("flight_number", "flight_no", "flightno");
    this.colSource = resolveRequiredFlightColumn("source_city", "source", "from_city");
    this.colDestination = resolveRequiredFlightColumn("destination_city", "destination", "to_city");
    this.colFare = resolveRequiredFlightColumn("price", "fare", "amount");
  }

  /**
   * Performs save operation.
   * @param booking parameter value
   * @return operation result
   */
  @Override
  public Booking save(Booking booking) {
    KeyHolder keyHolder = new GeneratedKeyHolder();

    jdbc.update(connection -> {
      PreparedStatement preparedStatement = connection.prepareStatement(saveQuery, Statement.RETURN_GENERATED_KEYS);
      preparedStatement.setInt(1, booking.getUserId());
      preparedStatement.setInt(2, booking.getFlightId());
      preparedStatement.setDate(3, Date.valueOf(booking.getBookingDate()));
      preparedStatement.setDate(4, Date.valueOf(booking.getJourneyDate()));
      preparedStatement.setBigDecimal(5, booking.getTotalAmount());
      preparedStatement.setString(6, booking.getStatus());
      return preparedStatement;
    }, keyHolder);

    Number key = keyHolder.getKey();
    if (key != null) {
      booking.setBookingId(key.intValue());
    }

    return booking;
  }

  /**
   * Performs find by user id operation.
   * @param userId parameter value
   * @return operation result
   */
  @Override
  public List<Booking> findByUserId(int userId) {
    return jdbc.query(
        findByUserIdQuery,
        (rs, rowNum) -> {
          Booking booking = new Booking();
          booking.setBookingId(rs.getInt("booking_id"));
          booking.setUserId(rs.getInt("user_id"));
          booking.setFlightId(rs.getInt("flight_id"));
          booking.setBookingDate(rs.getDate("booking_date").toLocalDate());
          booking.setJourneyDate(rs.getDate("journey_date").toLocalDate());
          booking.setTotalAmount(rs.getBigDecimal("total_amount"));
          booking.setStatus(rs.getString("status"));
          int passengerCount = rs.getInt("passenger_count");
          booking.setPassengerCount(passengerCount > 0 ? passengerCount : 1);
          return booking;
        },
        userId
    );
  }

  /**
   * Performs find detailed by user id operation.
   * @param userId parameter value
   * @return operation result
   */
  @Override
  public List<BookingView> findDetailedByUserId(int userId) {
    String sql = String.format(findDetailedByUserIdQueryTemplate, colFlightNo, colSource, colDestination);

    return jdbc.query(
        sql,
        (rs, rowNum) -> {
          BookingView view = new BookingView();
          view.setBookingId(rs.getInt("booking_id"));
          view.setUserId(rs.getInt("user_id"));
          view.setFlightId(rs.getInt("flight_id"));
          view.setBookingDate(rs.getDate("booking_date").toLocalDate());
          view.setJourneyDate(rs.getDate("journey_date").toLocalDate());
          view.setTotalAmount(rs.getBigDecimal("total_amount"));
          view.setStatus(rs.getString("status"));
          view.setFlightNo(rs.getString("flight_no"));
          view.setSource(rs.getString("source"));
          view.setDestination(rs.getString("destination"));
          int passengerCount = rs.getInt("passenger_count");
          view.setPassengerCount(passengerCount > 0 ? passengerCount : 1);
          return view;
        },
        userId
    );
  }

  /**
   * Performs find detailed all operation.
   * @return operation result
   */
  @Override
  public List<BookingView> findDetailedAll() {
    String sql = String.format(findDetailedAllQueryTemplate, colFlightNo, colSource, colDestination);

    return jdbc.query(
        sql,
        (rs, rowNum) -> {
          BookingView view = new BookingView();
          view.setBookingId(rs.getInt("booking_id"));
          view.setUserId(rs.getInt("user_id"));
          view.setFlightId(rs.getInt("flight_id"));
          view.setBookingDate(rs.getDate("booking_date").toLocalDate());
          view.setJourneyDate(rs.getDate("journey_date").toLocalDate());
          view.setTotalAmount(rs.getBigDecimal("total_amount"));
          view.setStatus(rs.getString("status"));
          view.setFlightNo(rs.getString("flight_no"));
          view.setSource(rs.getString("source"));
          view.setDestination(rs.getString("destination"));
          int passengerCount = rs.getInt("passenger_count");
          view.setPassengerCount(passengerCount > 0 ? passengerCount : 1);
          return view;
        }
    );
  }

  /**
   * Performs find by id and user id operation.
   * @param bookingId parameter value
   * @param userId parameter value
   * @return operation result
   */
  @Override
  public Optional<Booking> findByIdAndUserId(int bookingId, int userId) {
    List<Booking> bookings = jdbc.query(
        findByIdAndUserIdQuery,
        (rs, rowNum) -> {
          Booking booking = new Booking();
          booking.setBookingId(rs.getInt("booking_id"));
          booking.setUserId(rs.getInt("user_id"));
          booking.setFlightId(rs.getInt("flight_id"));
          booking.setBookingDate(rs.getDate("booking_date").toLocalDate());
          booking.setJourneyDate(rs.getDate("journey_date").toLocalDate());
          booking.setTotalAmount(rs.getBigDecimal("total_amount"));
          booking.setStatus(rs.getString("status"));
          int passengerCount = rs.getInt("passenger_count");
          booking.setPassengerCount(passengerCount > 0 ? passengerCount : 1);
          return booking;
        },
        bookingId,
        userId
    );

    if (bookings.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(bookings.get(0));
  }

  /**
   * Performs cancel booking operation.
   * @param bookingId parameter value
   * @param userId parameter value
   * @return operation result
   */
  @Override
  public boolean cancelBooking(int bookingId, int userId) {
    int updated = jdbc.update(
        cancelBookingQuery,
        bookingId,
        userId
    );
    return updated > 0;
  }

  /**
   * Performs find fare by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  @Override
  public java.math.BigDecimal findFareByBookingId(int bookingId) {
    return jdbc.queryForObject(
        String.format(findFareByBookingIdQueryTemplate, colFare),
        java.math.BigDecimal.class,
        bookingId
    );
  }

  /**
   * Performs resolve required flight column operation.
   * @param firstCandidate parameter value
   * @param secondCandidate parameter value
   * @param thirdCandidate parameter value
   * @return operation result
   */
  private String resolveRequiredFlightColumn(String firstCandidate, String secondCandidate, String thirdCandidate) {
    List<String> candidates = List.of(firstCandidate, secondCandidate, thirdCandidate);
    for (String candidate : candidates) {
      Integer count = jdbc.queryForObject(
          columnExistsQuery,
          Integer.class,
          "flights",
          candidate
      );
      if (count != null && count > 0) {
        return candidate;
      }
    }
    throw new IllegalStateException("Unable to resolve required flight column from: " + candidates);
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
