package com.deloitte.skyx.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents the BookingView component.
 */
public class BookingView {

  private Integer bookingId;
  private int userId;
  private Integer flightId;
  private String flightNo;
  private String source;
  private String destination;
  private LocalDate bookingDate;
  private LocalDate journeyDate;
  private BigDecimal totalAmount;
  private String status;
  private int passengerCount;

  /**
   * Performs get booking id operation.
   * @return operation result
   */
  public Integer getBookingId() {
    return bookingId;
  }

  /**
   * Performs set booking id operation.
   * @param bookingId parameter value
   */
  public void setBookingId(Integer bookingId) {
    this.bookingId = bookingId;
  }

  /**
   * Performs get user id operation.
   * @return operation result
   */
  public int getUserId() {
    return userId;
  }

  /**
   * Performs set user id operation.
   * @param userId parameter value
   */
  public void setUserId(int userId) {
    this.userId = userId;
  }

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
   * Performs get booking date operation.
   * @return operation result
   */
  public LocalDate getBookingDate() {
    return bookingDate;
  }

  /**
   * Performs set booking date operation.
   * @param bookingDate parameter value
   */
  public void setBookingDate(LocalDate bookingDate) {
    this.bookingDate = bookingDate;
  }

  /**
   * Performs get journey date operation.
   * @return operation result
   */
  public LocalDate getJourneyDate() {
    return journeyDate;
  }

  /**
   * Performs set journey date operation.
   * @param journeyDate parameter value
   */
  public void setJourneyDate(LocalDate journeyDate) {
    this.journeyDate = journeyDate;
  }

  /**
   * Performs get total amount operation.
   * @return operation result
   */
  public BigDecimal getTotalAmount() {
    return totalAmount;
  }

  /**
   * Performs set total amount operation.
   * @param totalAmount parameter value
   */
  public void setTotalAmount(BigDecimal totalAmount) {
    this.totalAmount = totalAmount;
  }

  /**
   * Performs get status operation.
   * @return operation result
   */
  public String getStatus() {
    return status;
  }

  /**
   * Performs set status operation.
   * @param status parameter value
   */
  public void setStatus(String status) {
    this.status = status;
  }

  /**
   * Performs get passenger count operation.
   * @return operation result
   */
  public int getPassengerCount() {
    return passengerCount;
  }

  /**
   * Performs set passenger count operation.
   * @param passengerCount parameter value
   */
  public void setPassengerCount(int passengerCount) {
    this.passengerCount = passengerCount;
  }
}
