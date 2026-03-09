package com.deloitte.skyx.model;


/**
 * Represents the User component.
 */
public class User {
  private Long id;
  private String email;
  private String passwordHash;
  private String role;

  /**
   * Performs get id operation.
   * @return operation result
   */
  public Long getId() { return id; }
  /**
   * Performs set id operation.
   * @param id parameter value
   */
  public void setId(Long id) { this.id = id; }

  /**
   * Performs get email operation.
   * @return operation result
   */
  public String getEmail() { return email; }
  /**
   * Performs set email operation.
   * @param email parameter value
   */
  public void setEmail(String email) { this.email = email; }

  /**
   * Performs get password hash operation.
   * @return operation result
   */
  public String getPasswordHash() { return passwordHash; }
  /**
   * Performs set password hash operation.
   * @param passwordHash parameter value
   */
  public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

  /**
   * Performs get role operation.
   * @return operation result
   */
  public String getRole() { return role; }
  /**
   * Performs set role operation.
   * @param role parameter value
   */
  public void setRole(String role) { this.role = role; }
}
