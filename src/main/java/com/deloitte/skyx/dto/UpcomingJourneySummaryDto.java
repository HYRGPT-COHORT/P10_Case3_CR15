package com.deloitte.skyx.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents the UpcomingJourneySummaryDto component.
 */
public class UpcomingJourneySummaryDto {

  private String flightNo;
  private LocalDate journeyDate;
  private int totalPassengers;
  private int totalBookings;
  private BigDecimal totalRevenue;
  private long daysUntilJourney;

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
   * Performs get total passengers operation.
   * @return operation result
   */
  public int getTotalPassengers() {
    return totalPassengers;
  }

  /**
   * Performs set total passengers operation.
   * @param totalPassengers parameter value
   */
  public void setTotalPassengers(int totalPassengers) {
    this.totalPassengers = totalPassengers;
  }

  /**
   * Performs get total bookings operation.
   * @return operation result
   */
  public int getTotalBookings() {
    return totalBookings;
  }

  /**
   * Performs set total bookings operation.
   * @param totalBookings parameter value
   */
  public void setTotalBookings(int totalBookings) {
    this.totalBookings = totalBookings;
  }

  /**
   * Performs get total revenue operation.
   * @return operation result
   */
  public BigDecimal getTotalRevenue() {
    return totalRevenue;
  }

  /**
   * Performs set total revenue operation.
   * @param totalRevenue parameter value
   */
  public void setTotalRevenue(BigDecimal totalRevenue) {
    this.totalRevenue = totalRevenue;
  }

  /**
   * Performs get days until journey operation.
   * @return operation result
   */
  public long getDaysUntilJourney() {
    return daysUntilJourney;
  }

  /**
   * Performs set days until journey operation.
   * @param daysUntilJourney parameter value
   */
  public void setDaysUntilJourney(long daysUntilJourney) {
    this.daysUntilJourney = daysUntilJourney;
  }
}
