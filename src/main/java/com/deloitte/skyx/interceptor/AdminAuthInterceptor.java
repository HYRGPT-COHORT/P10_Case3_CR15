package com.deloitte.skyx.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Represents the AdminAuthInterceptor component.
 */
public class AdminAuthInterceptor implements HandlerInterceptor {

  /**
   * Performs pre handle operation.
   * @param request parameter value
   * @param response parameter value
   * @param handler parameter value
   * @return operation result
   * @throws Exception when the operation cannot be completed
   */
  @Override
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
    HttpSession session = request.getSession(false);

    if (session == null) {
      response.sendRedirect(request.getContextPath() + "/admin/login");
      return false;
    }

    Object userRole = session.getAttribute("userRole");
    if (userRole == null || !"ADMIN".equals(userRole.toString())) {
      session.invalidate();
      response.sendRedirect(request.getContextPath() + "/admin/login");
      return false;
    }

    return true;
  }
}
