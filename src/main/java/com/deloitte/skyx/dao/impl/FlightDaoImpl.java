package com.deloitte.skyx.dao.impl;

import com.deloitte.skyx.dao.FlightDao;
import com.deloitte.skyx.model.Flight;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Represents the FlightDaoImpl component.
 */
@Repository
public class FlightDaoImpl implements FlightDao {

  private final JdbcTemplate jdbc;
  private final Environment environment;
  private final String colFlightId;
  private final String colFlightNo;
  private final String colSource;
  private final String colDestination;
  private final String colDepartureTime;
  private final String colArrivalTime;
  private final String colFare;
  private final String colSeats;
  private final String findAllQueryTemplate;
  private final String saveInsertQueryTemplate;
  private final String saveUpdateQueryTemplate;
  private final String findByFlightNoQueryTemplate;
  private final String searchFlightsQueryTemplate;
  private final String incrementSeatsQueryTemplate;
  private final String columnExistsQuery;
  private final String availableColumnsQuery;

  /**
   * Performs flight dao impl operation.
   * @param jdbc parameter value
   * @param environment parameter value
   */
  public FlightDaoImpl(JdbcTemplate jdbc, Environment environment) {
    this.jdbc = jdbc;
    this.environment = environment;
    this.findAllQueryTemplate = requiredProperty("query.flight.findAll");
    this.saveInsertQueryTemplate = requiredProperty("query.flight.saveInsert");
    this.saveUpdateQueryTemplate = requiredProperty("query.flight.saveUpdate");
    this.findByFlightNoQueryTemplate = requiredProperty("query.flight.findByFlightNo");
    this.searchFlightsQueryTemplate = requiredProperty("query.flight.searchFlights");
    this.incrementSeatsQueryTemplate = requiredProperty("query.flight.incrementSeats");
    this.columnExistsQuery = requiredProperty("query.common.columnExists");
    this.availableColumnsQuery = requiredProperty("query.common.availableColumns");
    this.colFlightId = resolveColumn("flights", Arrays.asList("flight_id", "id"), Arrays.asList("id"));
    this.colFlightNo = resolveColumn("flights", Arrays.asList("flight_no", "flight_number", "flightno"), Arrays.asList("flight", "number", "no"));
    this.colSource = resolveColumn("flights", Arrays.asList("source", "from_city", "origin"), Arrays.asList("source", "from", "origin"));
    this.colDestination = resolveColumn("flights", Arrays.asList("destination", "to_city", "dest"), Arrays.asList("destination", "dest", "to"));
    this.colDepartureTime = resolveColumn("flights", Arrays.asList("departure_time", "departure"), Arrays.asList("depart"));
    this.colArrivalTime = resolveColumn("flights", Arrays.asList("arrival_time", "arrival"), Arrays.asList("arriv"));
    this.colFare = resolveColumn("flights", Arrays.asList("fare", "price", "amount"), Arrays.asList("fare", "price", "amount", "cost"));
    this.colSeats = resolveColumn("flights", Arrays.asList("seats", "available_seats", "seat_count"), Arrays.asList("seat", "capacity"));
  }

  /**
   * Performs find all operation.
   * @return operation result
   */
  @Override
  public List<Flight> findAll() {
    String sql = String.format(
        findAllQueryTemplate,
        colFlightId,
        colFlightNo,
        colSource,
        colDestination,
        colDepartureTime,
        colArrivalTime,
        colFare,
        colSeats,
        colFlightId
    );

    return jdbc.query(
        sql,
        (rs, rowNum) -> {
          Flight flight = new Flight();
          flight.setFlightId(rs.getInt("flight_id"));
          flight.setFlightNo(rs.getString("flight_no"));
          flight.setSource(rs.getString("source"));
          flight.setDestination(rs.getString("destination"));
          flight.setDepartureTime(rs.getString("departure_time"));
          flight.setArrivalTime(rs.getString("arrival_time"));
          flight.setFare(rs.getBigDecimal("fare"));
          flight.setSeats(rs.getInt("seats"));
          return flight;
        }
    );
  }

  /**
   * Performs save operation.
   * @param flight parameter value
   * @return operation result
   */
  @Override
  public Flight save(Flight flight) {
    if (flight.getFlightId() == null) {
      String insertSql = String.format(
          saveInsertQueryTemplate,
          colFlightNo,
          colSource,
          colDestination,
          colDepartureTime,
          colArrivalTime,
          colFare,
          colSeats
      );

      KeyHolder keyHolder = new GeneratedKeyHolder();
      jdbc.update(connection -> {
        PreparedStatement preparedStatement = connection.prepareStatement(
            insertSql,
            Statement.RETURN_GENERATED_KEYS
        );
        preparedStatement.setString(1, flight.getFlightNo());
        preparedStatement.setString(2, flight.getSource());
        preparedStatement.setString(3, flight.getDestination());
        preparedStatement.setString(4, flight.getDepartureTime());
        preparedStatement.setString(5, flight.getArrivalTime());
        preparedStatement.setBigDecimal(6, flight.getFare());
        preparedStatement.setInt(7, flight.getSeats());
        return preparedStatement;
      }, keyHolder);

      Number key = keyHolder.getKey();
      if (key != null) {
        flight.setFlightId(key.intValue());
      }
      return flight;
    }

    String updateSql = String.format(
        saveUpdateQueryTemplate,
        colFlightNo,
        colSource,
        colDestination,
        colDepartureTime,
        colArrivalTime,
        colFare,
        colSeats,
        colFlightId
    );

    jdbc.update(
        updateSql,
        flight.getFlightNo(),
        flight.getSource(),
        flight.getDestination(),
        flight.getDepartureTime(),
        flight.getArrivalTime(),
        flight.getFare(),
        flight.getSeats(),
        flight.getFlightId()
    );
    return flight;
  }

  /**
   * Performs find by flight no operation.
   * @param flightNo parameter value
   * @return operation result
   */
  @Override
  public Optional<Flight> findByFlightNo(String flightNo) {
    String sql = String.format(
        findByFlightNoQueryTemplate,
        colFlightId,
        colFlightNo,
        colSource,
        colDestination,
        colDepartureTime,
        colArrivalTime,
        colFare,
        colSeats,
        colFlightNo
    );

    List<Flight> flights = jdbc.query(
        sql,
        (rs, rowNum) -> {
          Flight flight = new Flight();
          flight.setFlightId(rs.getInt("flight_id"));
          flight.setFlightNo(rs.getString("flight_no"));
          flight.setSource(rs.getString("source"));
          flight.setDestination(rs.getString("destination"));
          flight.setDepartureTime(rs.getString("departure_time"));
          flight.setArrivalTime(rs.getString("arrival_time"));
          flight.setFare(rs.getBigDecimal("fare"));
          flight.setSeats(rs.getInt("seats"));
          return flight;
        },
        flightNo
    );

    if (flights.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(flights.get(0));
  }

  /**
   * Performs search flights operation.
   * @param source parameter value
   * @param destination parameter value
   * @return operation result
   */
  @Override
  public List<Flight> searchFlights(String source, String destination) {
    String sql = String.format(
        searchFlightsQueryTemplate,
        colFlightId,
        colFlightNo,
        colSource,
        colDestination,
        colDepartureTime,
        colArrivalTime,
        colFare,
        colSeats,
        colSource,
        colDestination,
        colFlightNo
    );

    return jdbc.query(
        sql,
        (rs, rowNum) -> {
          Flight flight = new Flight();
          flight.setFlightId(rs.getInt("flight_id"));
          flight.setFlightNo(rs.getString("flight_no"));
          flight.setSource(rs.getString("source"));
          flight.setDestination(rs.getString("destination"));
          flight.setDepartureTime(rs.getString("departure_time"));
          flight.setArrivalTime(rs.getString("arrival_time"));
          flight.setFare(rs.getBigDecimal("fare"));
          flight.setSeats(rs.getInt("seats"));
          return flight;
        },
        source,
        destination
    );
  }

  /**
   * Performs increment seats operation.
   * @param flightId parameter value
   * @param seatsToAdd parameter value
   */
  @Override
  public void incrementSeats(Integer flightId, int seatsToAdd) {
    String sql = String.format(
        incrementSeatsQueryTemplate,
        colSeats,
        colSeats,
        colFlightId
    );
    jdbc.update(sql, seatsToAdd, flightId);
  }

  /**
   * Performs resolve column operation.
   * @param tableName parameter value
   * @param candidates parameter value
   * @param hints parameter value
   * @return operation result
   */
  private String resolveColumn(String tableName, List<String> candidates, List<String> hints) {
    for (String candidate : candidates) {
      Integer count = jdbc.queryForObject(
          columnExistsQuery,
          Integer.class,
          tableName,
          candidate
      );
      if (count != null && count > 0) {
        return candidate;
      }
    }

    List<String> availableColumns = jdbc.query(
        availableColumnsQuery,
        (rs, rowNum) -> rs.getString("column_name"),
        tableName
    );

    for (String availableColumn : availableColumns) {
      String normalized = availableColumn.toLowerCase();
      for (String hint : hints) {
        if (normalized.contains(hint.toLowerCase())) {
          return availableColumn;
        }
      }
    }

    throw new IllegalStateException(
        "Required column not found in table '" + tableName + "'. Checked exact names: " + candidates + ", hints: " + hints + ", available: " + availableColumns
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
