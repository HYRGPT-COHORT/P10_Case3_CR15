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
    <a href="<c:url value='/admin/dashboard'/>">
      <i class="fa-solid fa-plane-departure" style="color:#04AA6D;"></i> SKY X
    </a>
  </li>

  <li class="right"><a href="<c:url value='/admin/logout'/>">Logout</a></li>
  <li class="right"><a href="#">Welcome Admin: <c:out value="${sessionScope.adminEmail}"/></a></li>
  <li class="right"><a href="<c:url value='/admin/flights'/>">View Flights</a></li>
  <li class="right"><a href="<c:url value='/admin/flights/add'/>">Add Flight</a></li>
</ul>