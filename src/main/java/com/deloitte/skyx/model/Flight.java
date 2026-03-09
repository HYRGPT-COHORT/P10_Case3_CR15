package com.deloitte.skyx.model;

import java.math.BigDecimal;

/**
 * Represents the Flight component.
 */
public class Flight {

  private Integer flightId;
  private String flightNo;
  private String source;
  private String destination;
  private String departureTime;
  private String arrivalTime;
  private BigDecimal fare;
  private int seats;

  /**
   * Performs get flight id operation.
   * @return operation result
   */
  public Integer getFlightId() {
    return flightId;
  }

  /**
   * Performs set flight id operation.
   * @param flightId parameter value
   */
  public void setFlightId(Integer flightId) {
    this.flightId = flightId;
  }

  /**
   * Performs get flight no operation.
   * @return operation result
   */
  public String getFlightNo() {
    return flightNo;
  }

  /**
   * Performs set flight no operation.
   * @param flightNo parameter value
   */
  public void setFlightNo(String flightNo) {
    this.flightNo = flightNo;
  }

  /**
   * Performs get source operation.
   * @return operation result
   */
  public String getSource() {
    return source;
  }

  /**
   * Performs set source operation.
   * @param source parameter value
   */
  public void setSource(String source) {
    this.source = source;
  }

  /**
   * Performs get destination operation.
   * @return operation result
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Performs set destination operation.
   * @param destination parameter value
   */
  public void setDestination(String destination) {
    this.destination = destination;
  }

  /**
   * Performs get departure time operation.
   * @return operation result
   */
  public String getDepartureTime() {
    return departureTime;
  }

  /**
   * Performs set departure time operation.
   * @param departureTime parameter value
   */
  public void setDepartureTime(String departureTime) {
    this.departureTime = departureTime;
  }

  /**
   * Performs get arrival time operation.
   * @return operation result
   */
  public String getArrivalTime() {
    return arrivalTime;
  }

  /**
   * Performs set arrival time operation.
   * @param arrivalTime parameter value
   */
  public void setArrivalTime(String arrivalTime) {
    this.arrivalTime = arrivalTime;
  }

  /**
   * Performs get fare operation.
   * @return operation result
   */
  public BigDecimal getFare() {
    return fare;
  }

  /**
   * Performs set fare operation.
   * @param fare parameter value
   */
  public void setFare(BigDecimal fare) {
    this.fare = fare;
  }

  /**
   * Performs get seats operation.
   * @return operation result
   */
  public int getSeats() {
    return seats;
  }

  /**
   * Performs set seats operation.
   * @param seats parameter value
   */
  public void setSeats(int seats) {
    this.seats = seats;
  }
}
