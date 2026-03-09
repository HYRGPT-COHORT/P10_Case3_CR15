package com.deloitte.skyx.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents the Ticket component.
 */
public class Ticket {

  private Integer pnrNo;
  private Integer bookingId;
  private String passengerName;
  private Integer passengerAge;
  private String passengerGender;
  private BigDecimal fare;
  private LocalDate journeyDate;
  private String status;

  /**
   * Performs get pnr no operation.
   * @return operation result
   */
  public Integer getPnrNo() {
    return pnrNo;
  }

  /**
   * Performs set pnr no operation.
   * @param pnrNo parameter value
   */
  public void setPnrNo(Integer pnrNo) {
    this.pnrNo = pnrNo;
  }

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
   * Performs get passenger name operation.
   * @return operation result
   */
  public String getPassengerName() {
    return passengerName;
  }

  /**
   * Performs set passenger name operation.
   * @param passengerName parameter value
   */
  public void setPassengerName(String passengerName) {
    this.passengerName = passengerName;
  }

  /**
   * Performs get passenger age operation.
   * @return operation result
   */
  public Integer getPassengerAge() {
    return passengerAge;
  }

  /**
   * Performs set passenger age operation.
   * @param passengerAge parameter value
   */
  public void setPassengerAge(Integer passengerAge) {
    this.passengerAge = passengerAge;
  }

  /**
   * Performs get passenger gender operation.
   * @return operation result
   */
  public String getPassengerGender() {
    return passengerGender;
  }

  /**
   * Performs set passenger gender operation.
   * @param passengerGender parameter value
   */
  public void setPassengerGender(String passengerGender) {
    this.passengerGender = passengerGender;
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
}
