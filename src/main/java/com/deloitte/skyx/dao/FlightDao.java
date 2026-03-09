package com.deloitte.skyx.dao;

import com.deloitte.skyx.model.Flight;
import java.util.List;
import java.util.Optional;

/**
 * Defines the contract for FlightDao operations.
 */
public interface FlightDao {
  /**
   * Performs find all operation.
   * @return operation result
   */
  List<Flight> findAll();
  /**
   * Performs save operation.
   * @param flight parameter value
   * @return operation result
   */
  Flight save(Flight flight);
  /**
   * Performs find by flight no operation.
   * @param flightNo parameter value
   * @return operation result
   */
  Optional<Flight> findByFlightNo(String flightNo);
  /**
   * Performs search flights operation.
   * @param source parameter value
   * @param destination parameter value
   * @return operation result
   */
  List<Flight> searchFlights(String source, String destination);
  /**
   * Performs increment seats operation.
   * @param flightId parameter value
   * @param seatsToAdd parameter value
   */
  void incrementSeats(Integer flightId, int seatsToAdd);
}
