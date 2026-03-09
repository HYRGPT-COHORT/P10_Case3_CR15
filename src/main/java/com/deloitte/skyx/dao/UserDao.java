package com.deloitte.skyx.dao;

import com.deloitte.skyx.model.User;

import java.util.Optional;

/**
 * Defines the contract for UserDao operations.
 */
public interface UserDao {
  /**
   * Performs exists by email operation.
   * @param email parameter value
   * @return operation result
   */
  boolean existsByEmail(String email);
  /**
   * Performs insert operation.
   * @param email parameter value
   * @param passwordHash parameter value
   * @param role parameter value
   */
  void insert(String email, String passwordHash, String role);
  /**
   * Performs find by email operation.
   * @param email parameter value
   * @return operation result
   */
  Optional<User> findByEmail(String email);
}
