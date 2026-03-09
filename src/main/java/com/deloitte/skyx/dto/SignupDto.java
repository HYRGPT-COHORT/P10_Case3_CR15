package com.deloitte.skyx.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * Represents the SignupDto component.
 */
public class SignupDto {

  @NotBlank(message = "Email is required")
  @Email(message = "Enter a valid email")
  private String email;

  @NotBlank(message = "Password is required")
  @Size(min = 6, message = "Password must be at least 6 characters")
  private String password;

  @NotBlank(message = "Role is required")
  @Pattern(regexp = "ADMIN|USER", message = "Role must be Admin or User")
  private String role;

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
   * Performs get password operation.
   * @return operation result
   */
  public String getPassword() { return password; }
  /**
   * Performs set password operation.
   * @param password parameter value
   */
  public void setPassword(String password) { this.password = password; }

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
