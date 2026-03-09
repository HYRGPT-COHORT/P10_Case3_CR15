package com.deloitte.skyx.exception;

/**
 * Represents the UserNotFoundException component.
 */
public class UserNotFoundException extends RuntimeException {

  /**
   * Performs user not found exception operation.
   * @param message parameter value
   */
  public UserNotFoundException(String message) {
    super(message);
  }
}
