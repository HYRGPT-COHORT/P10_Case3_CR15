package com.deloitte.skyx.exception;

/**
 * Represents the FlightNotFoundException component.
 */
public class FlightNotFoundException extends RuntimeException {

  /**
   * Performs flight not found exception operation.
   * @param message parameter value
   */
  public FlightNotFoundException(String message) {
    super(message);
  }
}
