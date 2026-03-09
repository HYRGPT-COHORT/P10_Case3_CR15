package com.deloitte.skyx.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * Represents the PassengerDetailDto component.
 */
public class PassengerDetailDto {

  @NotBlank(message = "Passenger name is required")
  private String passengerName;

  @NotBlank(message = "Passenger email is required")
  @Email(message = "Enter a valid passenger email")
  private String passengerEmail;

  @NotBlank(message = "Passenger phone is required")
  private String passengerPhone;

  @Min(value = 1, message = "Passenger age is required")
  private Integer passengerAge;

  @NotBlank(message = "Passenger gender is required")
  @Pattern(regexp = "MALE|FEMALE|OTHER", message = "Passenger gender must be MALE, FEMALE or OTHER")
  private String passengerGender;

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
   * Performs get passenger email operation.
   * @return operation result
   */
  public String getPassengerEmail() {
    return passengerEmail;
  }

  /**
   * Performs set passenger email operation.
   * @param passengerEmail parameter value
   */
  public void setPassengerEmail(String passengerEmail) {
    this.passengerEmail = passengerEmail;
  }

  /**
   * Performs get passenger phone operation.
   * @return operation result
   */
  public String getPassengerPhone() {
    return passengerPhone;
  }

  /**
   * Performs set passenger phone operation.
   * @param passengerPhone parameter value
   */
  public void setPassengerPhone(String passengerPhone) {
    this.passengerPhone = passengerPhone;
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
}
