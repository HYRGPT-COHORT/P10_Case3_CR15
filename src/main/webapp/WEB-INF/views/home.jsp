<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>FlightReservationSystem</title>
</head>
<body>

  <jsp:include page="components/navbar.jsp" />
  <jsp:include page="components/allcss.jsp" />
  
  <jsp:include page="user/search_flight_dashboard_form.jsp" />

  <div class="container" style="margin-top:20px; margin-bottom:40px;">
    <c:if test="${not empty errorMsg}">
      <p style="color:#dc3545; text-align:center;">${errorMsg}</p>
    </c:if>

    <c:if test="${not empty from and not empty to}">
      <h3 class="main-heading" style="margin-bottom:10px;">Available Flights (${from} to ${to})</h3>
      <c:choose>
        <c:when test="${empty flights}">
          <p style="text-align:center;">No flights found for selected route.</p>
        </c:when>
        <c:otherwise>
          <table style="width:100%; border-collapse:collapse; background:#fff;">
            <thead>
              <tr style="background:#333; color:#fff;">
                <th style="padding:10px;">Flight No</th>
                <th style="padding:10px;">Departure</th>
                <th style="padding:10px;">Arrival</th>
                <th style="padding:10px;">Fare</th>
                <th style="padding:10px;">Seats</th>
                <th style="padding:10px;">Action</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="f" items="${flights}">
                <tr style="border-bottom:1px solid #ddd; text-align:center;">
                  <td style="padding:10px;"><b><c:out value="${f.flightNo}"/></b></td>
                  <td style="padding:10px;"><c:out value="${f.departureTime}"/></td>
                  <td style="padding:10px;"><c:out value="${f.arrivalTime}"/></td>
                  <td style="padding:10px;">₹ <fmt:formatNumber value="${f.fare}" minFractionDigits="2" maxFractionDigits="2" /></td>
                  <td style="padding:10px;"><c:out value="${f.seats}"/></td>
                  <td style="padding:10px;">
                    <c:choose>
                      <c:when test="${sessionScope.userRole eq 'USER'}">
                        <a href="<c:url value='/user/flight/booking?flightNo=${f.flightNo}'/>">Book Now</a>
                      </c:when>
                      <c:otherwise>
                        <a href="<c:url value='/user/login'/>">Login to Book</a>
                      </c:otherwise>
                    </c:choose>
                  </td>
                </tr>
              </c:forEach>
            </tbody>
          </table>
        </c:otherwise>
      </c:choose>
    </c:if>
  </div>

  <jsp:include page="components/footer.jsp" />

</body>
</html>