package com.deloitte.skyx.dto;

import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

/**
 * Represents the PassengerDto component.
 */
public class PassengerDto {

  @Valid
  @Size(min = 1, message = "At least one passenger is required")
  private List<PassengerDetailDto> passengers = new ArrayList<>();

  /**
   * Performs get passengers operation.
   * @return operation result
   */
  public List<PassengerDetailDto> getPassengers() {
    return passengers;
  }

  /**
   * Performs set passengers operation.
   * @param passengers parameter value
   */
  public void setPassengers(List<PassengerDetailDto> passengers) {
    this.passengers = passengers;
  }
}
