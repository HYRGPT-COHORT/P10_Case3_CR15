package com.deloitte.skyx.exception;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.deloitte.skyx.dto.LoginDto;
import com.deloitte.skyx.dto.SignupDto;

/**
 * Represents the GlobalExceptionHandler component.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Performs handle user not found exception operation.
   * @param exception parameter value
   * @param request parameter value
   * @return operation result
   */
  @ExceptionHandler(UserNotFoundException.class)
  public ModelAndView handleUserNotFoundException(UserNotFoundException exception,
                                                  HttpServletRequest request) {
    return buildAuthAwareModelAndView(request.getRequestURI(), exception.getMessage());
  }

  /**
   * Performs handle user already exists exception operation.
   * @param exception parameter value
   * @param request parameter value
   * @return operation result
   */
  @ExceptionHandler(UserAlreadyExistsException.class)
  public ModelAndView handleUserAlreadyExistsException(UserAlreadyExistsException exception,
                                                       HttpServletRequest request) {
    return buildAuthAwareModelAndView(request.getRequestURI(), exception.getMessage());
  }

  /**
   * Performs handle flight not found exception operation.
   * @param exception parameter value
   * @param request parameter value
   * @return operation result
   */
  @ExceptionHandler(FlightNotFoundException.class)
  public ModelAndView handleFlightNotFoundException(FlightNotFoundException exception,
                                                    HttpServletRequest request) {
    return buildAuthAwareModelAndView(request.getRequestURI(), exception.getMessage());
  }

  /**
   * Performs handle illegal argument exception operation.
   * @param exception parameter value
   * @param request parameter value
   * @return operation result
   */
  @ExceptionHandler(IllegalArgumentException.class)
  public ModelAndView handleIllegalArgumentException(IllegalArgumentException exception,
                                                     HttpServletRequest request) {
    return buildAuthAwareModelAndView(request.getRequestURI(), exception.getMessage());
  }

  /**
   * Performs handle generic exception operation.
   * @param exception parameter value
   * @param request parameter value
   * @return operation result
   */
  @ExceptionHandler(Exception.class)
  public ModelAndView handleGenericException(Exception exception, HttpServletRequest request) {
    return buildAuthAwareModelAndView(request.getRequestURI(), "Something went wrong. Please try again.");
  }

  /**
   * Performs build auth aware model and view operation.
   * @param requestUri parameter value
   * @param errorMessage parameter value
   * @return operation result
   */
  private ModelAndView buildAuthAwareModelAndView(String requestUri, String errorMessage) {
    ModelAndView modelAndView = new ModelAndView();

    if (requestUri != null && requestUri.contains("/user/signup")) {
      modelAndView.setViewName("auth/signup");
      modelAndView.addObject("signupForm", new SignupDto());
      modelAndView.addObject("errorMsg", errorMessage);
      return modelAndView;
    }

    if (requestUri != null && requestUri.contains("/user/login")) {
      LoginDto loginDto = new LoginDto();
      loginDto.setRole("USER");
      modelAndView.setViewName("auth/login");
      modelAndView.addObject("loginForm", loginDto);
      modelAndView.addObject("errorMsg", errorMessage);
      return modelAndView;
    }

    if (requestUri != null && requestUri.contains("/admin/login")) {
      LoginDto loginDto = new LoginDto();
      loginDto.setRole("ADMIN");
      modelAndView.setViewName("auth/login");
      modelAndView.addObject("loginForm", loginDto);
      modelAndView.addObject("errorMsg", errorMessage);
      return modelAndView;
    }

    modelAndView.setViewName("home");
    modelAndView.addObject("errorMsg", errorMessage);
    return modelAndView;
  }
}
