package com.deloitte.skyx.exception;

/**
 * Represents the UserAlreadyExistsException component.
 */
public class UserAlreadyExistsException extends RuntimeException {

  /**
   * Performs user already exists exception operation.
   * @param message parameter value
   */
  public UserAlreadyExistsException(String message) {
    super(message);
  }
}
