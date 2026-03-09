package com.deloitte.skyx.dto;

/**
 * Represents the LoginResponseDto component.
 */
public class LoginResponseDto {

  private final boolean success;
  private final String message;

  /**
   * Performs login response dto operation.
   * @param success parameter value
   * @param message parameter value
   */
  public LoginResponseDto(boolean success, String message) {
    this.success = success;
    this.message = message;
  }

  /**
   * Performs is success operation.
   * @return operation result
   */
  public boolean isSuccess() {
    return success;
  }

  /**
   * Performs get message operation.
   * @return operation result
   */
  public String getMessage() {
    return message;
  }
}
