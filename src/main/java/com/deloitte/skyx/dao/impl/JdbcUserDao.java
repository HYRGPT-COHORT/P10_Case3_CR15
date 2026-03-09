package com.deloitte.skyx.dao.impl;

import com.deloitte.skyx.dao.UserDao;
import com.deloitte.skyx.model.User;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Represents the JdbcUserDao component.
 */
@Repository
public class JdbcUserDao implements UserDao {

  private final JdbcTemplate jdbc;
  private final Environment environment;
  private final String colUserId;
  private final String colPassword;
  private final String existsByEmailQuery;
  private final String insertUserQueryTemplate;
  private final String findByEmailQueryTemplate;
  private final String columnExistsQuery;

  /**
   * Performs jdbc user dao operation.
   * @param jdbc parameter value
   * @param environment parameter value
   */
  public JdbcUserDao(JdbcTemplate jdbc, Environment environment) {
    this.jdbc = jdbc;
    this.environment = environment;
    this.existsByEmailQuery = requiredProperty("query.user.existsByEmail");
    this.insertUserQueryTemplate = requiredProperty("query.user.insert");
    this.findByEmailQueryTemplate = requiredProperty("query.user.findByEmail");
    this.columnExistsQuery = requiredProperty("query.common.columnExists");
    this.colUserId = columnExists("users", "user_id") ? "user_id" : "id";
    this.colPassword = columnExists("users", "password") ? "password" : "password_hash";
  }

  /**
   * Performs exists by email operation.
   * @param email parameter value
   * @return operation result
   */
  @Override
  public boolean existsByEmail(String email) {
    Integer count = jdbc.queryForObject(
        existsByEmailQuery,
        Integer.class,
        email
    );
    return count != null && count > 0;
  }

  /**
   * Performs insert operation.
   * @param email parameter value
   * @param passwordHash parameter value
   * @param role parameter value
   */
  @Override
  public void insert(String email, String passwordHash, String role) {
    jdbc.update(
        String.format(insertUserQueryTemplate, colPassword),
        email, passwordHash, role
    );
  }

  /**
   * Performs find by email operation.
   * @param email parameter value
   * @return operation result
   */
  @Override
  public Optional<User> findByEmail(String email) {
    List<User> users = jdbc.query(
        String.format(findByEmailQueryTemplate, colUserId, colPassword),
        (rs, rowNum) -> {
          User user = new User();
          user.setId(rs.getLong("user_id"));
          user.setEmail(rs.getString("email"));
          user.setPasswordHash(rs.getString("password_value"));
          user.setRole(rs.getString("role"));
          return user;
        },
        email
    );

    if (users.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(users.get(0));
  }

  /**
   * Performs column exists operation.
   * @param tableName parameter value
   * @param columnName parameter value
   * @return operation result
   */
  private boolean columnExists(String tableName, String columnName) {
    Integer count = jdbc.queryForObject(
        columnExistsQuery,
        Integer.class,
        tableName,
        columnName
    );
    return count != null && count > 0;
  }

  /**
   * Performs required property operation.
   * @param key parameter value
   * @return operation result
   */
  private String requiredProperty(String key) {
    String value = environment.getProperty(key);
    if (value == null || value.isBlank()) {
      throw new IllegalStateException("Missing required property: " + key);
    }
    return value;
  }
}
