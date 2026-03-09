<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<link rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"
      integrity="sha512-DTOQO9RWCH3ppGqcWaEA1BIZOC6xxalwEsw9c2QQeAIftl+Vegovlnee1c9QX4TctnWMn13TZye+giMm8e2LwA=="
      crossorigin="anonymous" referrerpolicy="no-referrer" />

<style>
  ul { list-style-type:none; margin:0; padding:0; overflow:hidden; background-color:#333; width:100%; }
  li { float:left; }
  li a { display:block; color:white; text-align:center; padding:14px 16px; text-decoration:none; font-size:20px; }
  li a:hover { background-color:#04AA6D; }

  .right { float:right; }

  @media only screen and (max-width: 600px) {
    li, .right { float:none; width:100%; text-align:center; }
  }
</style>

<ul>
  <li>
    <a href="<c:url value='/'/>">
      <i class="fa-solid fa-plane-departure" style="color:#04AA6D;"></i> SKY X
    </a>
  </li>

  <c:choose>
    <c:when test="${not empty hideUserActions}">
    </c:when>
    <c:when test="${sessionScope.userRole eq 'USER'}">
      <li class="right"><a href="<c:url value='/user/logout'/>">Logout</a></li>
      <li class="right"><a href="<c:url value='/user/dashboard'/>">User Dashboard</a></li>
      <li class="right"><a href="#">${sessionScope.userEmail}</a></li>
    </c:when>
    <c:otherwise>
      <c:if test="${empty hideUserActions}">
        <li class="right"><a href="<c:url value='/user/login'/>">Login</a></li>
        <li class="right"><a href="<c:url value='/user/signup'/>">Signup</a></li>
      </c:if>
      <li class="right"><a href="<c:url value='/home'/>">Search Flights</a></li>
    </c:otherwise>
  </c:choose>
</ul>