package com.deloitte.skyx.dto;

/**
 * Represents the SignupResponseDto component.
 */
public class SignupResponseDto {

  private final boolean success;
  private final String message;

  /**
   * Performs signup response dto operation.
   * @param success parameter value
   * @param message parameter value
   */
  public SignupResponseDto(boolean success, String message) {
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
