package com.deloitte.skyx.dao;

import com.deloitte.skyx.model.Booking;
import com.deloitte.skyx.model.BookingView;
import java.util.List;
import java.util.Optional;

/**
 * Defines the contract for BookingDao operations.
 */
public interface BookingDao {
  /**
   * Performs save operation.
   * @param booking parameter value
   * @return operation result
   */
  Booking save(Booking booking);
  /**
   * Performs find by user id operation.
   * @param userId parameter value
   * @return operation result
   */
  List<Booking> findByUserId(int userId);
  /**
   * Performs find detailed by user id operation.
   * @param userId parameter value
   * @return operation result
   */
  List<BookingView> findDetailedByUserId(int userId);
  /**
   * Performs find detailed all operation.
   * @return operation result
   */
  List<BookingView> findDetailedAll();
  /**
   * Performs find by id and user id operation.
   * @param bookingId parameter value
   * @param userId parameter value
   * @return operation result
   */
  Optional<Booking> findByIdAndUserId(int bookingId, int userId);
  /**
   * Performs cancel booking operation.
   * @param bookingId parameter value
   * @param userId parameter value
   * @return operation result
   */
  boolean cancelBooking(int bookingId, int userId);
  /**
   * Performs find fare by booking id operation.
   * @param bookingId parameter value
   * @return operation result
   */
  java.math.BigDecimal findFareByBookingId(int bookingId);
}
