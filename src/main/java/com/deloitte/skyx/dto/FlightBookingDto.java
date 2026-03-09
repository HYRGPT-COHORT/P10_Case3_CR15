package com.deloitte.skyx.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * Represents the FlightBookingDto component.
 */
public class FlightBookingDto {

  @NotBlank(message = "Flight number is required")
  private String flightNo;

  @NotBlank(message = "Journey date is required")
  private String journeyDate;

  @Min(value = 1, message = "Passengers must be at least 1")
  private int passengers;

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
  public String getJourneyDate() {
    return journeyDate;
  }

  /**
   * Performs set journey date operation.
   * @param journeyDate parameter value
   */
  public void setJourneyDate(String journeyDate) {
    this.journeyDate = journeyDate;
  }

  /**
   * Performs get passengers operation.
   * @return operation result
   */
  public int getPassengers() {
    return passengers;
  }

  /**
   * Performs set passengers operation.
   * @param passengers parameter value
   */
  public void setPassengers(int passengers) {
    this.passengers = passengers;
  }
}
