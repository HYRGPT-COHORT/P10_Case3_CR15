package com.deloitte.skyx.config;

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import javax.servlet.Filter;

/**
 * Bootstraps DispatcherServlet and UTF-8 request/response encoding for the web application.
 */
public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

  /**
   * Performs get root config classes operation.
   * @return operation result
   */
  @Override
  protected Class<?>[] getRootConfigClasses() {
    return null;
  }

  /**
   * Performs get servlet config classes operation.
   * @return operation result
   */
  @Override
  protected Class<?>[] getServletConfigClasses() {
    return new Class<?>[] { AppConfig.class };
  }

  /**
   * Performs get servlet mappings operation.
   * @return operation result
   */
  @Override
  protected String[] getServletMappings() {
    return new String[] { "/" };
  }

  /**
   * Performs get servlet filters operation.
   * @return operation result
   */
  @Override
  protected Filter[] getServletFilters() {
    CharacterEncodingFilter f = new CharacterEncodingFilter();
    f.setEncoding("UTF-8");
    f.setForceEncoding(true);
    return new Filter[] { f };
  }
}
