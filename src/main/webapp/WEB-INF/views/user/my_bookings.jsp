<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>My Bookings</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />
  <c:set var="today" value="<%= java.time.LocalDate.now() %>" />

  <div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h2 class="mb-0">My Bookings</h2>
      <a class="btn btn-outline-secondary" href="<c:url value='/user/dashboard'/>">Back to Dashboard</a>
    </div>

    <c:if test="${not empty succMsg}">
      <div class="alert alert-success">${succMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
      <div class="alert alert-danger">${errorMsg}</div>
    </c:if>

    <div class="card shadow-sm">
      <div class="card-body p-0">
        <div class="table-responsive">
          <table class="table table-striped mb-0">
            <thead class="table-dark">
              <tr>
                <th>Booking ID</th>
                <th>Flight No</th>
                <th>Journey Date</th>
                <th>Passengers</th>
                <th>Total Amount</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              <c:choose>
                <c:when test="${empty bookings}">
                  <tr><td colspan="7" class="text-center">No bookings found.</td></tr>
                </c:when>
                <c:otherwise>
                  <c:forEach var="b" items="${bookings}">
                    <tr>
                      <td><c:out value="${b.bookingId}"/></td>
                      <td><c:out value="${b.flightNo}"/></td>
                      <td><c:out value="${b.journeyDate}"/></td>
                      <td><c:out value="${b.passengerCount}"/></td>
                      <td>₹ <fmt:formatNumber value="${b.totalAmount}" minFractionDigits="2" maxFractionDigits="2" /></td>
                      <td><c:out value="${b.status}"/></td>
                      <td>
                        <a class="btn btn-sm btn-primary" href="<c:url value='/user/bookings/ticket?bookingId=${b.bookingId}'/>">View Ticket</a>
                        <form action="${pageContext.request.contextPath}/user/bookings/cancel" method="post" style="display:inline;">
                          <input type="hidden" name="bookingId" value="${b.bookingId}"/>
                          <button type="submit" class="btn btn-sm btn-danger" <c:if test="${b.status ne 'CONFIRMED' or b.journeyDate lt today}">disabled="disabled"</c:if>>Cancel Ticket</button>
                        </form>
                      </td>
                    </tr>
                  </c:forEach>
                </c:otherwise>
              </c:choose>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="../components/footer.jsp" />
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
