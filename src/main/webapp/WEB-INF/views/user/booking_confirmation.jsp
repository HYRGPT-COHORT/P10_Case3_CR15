<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Booking Confirmation</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />

  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-lg-8">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <h2 class="text-success">Booking Confirmed</h2>
            <p class="mb-4">Your booking has been completed successfully.</p>

            <table class="table table-bordered">
              <tr><th>Booking ID</th><td><c:out value="${booking.bookingId}"/></td></tr>
              <tr><th>Flight No</th><td><c:out value="${booking.flightNo}"/></td></tr>
              <tr><th>Route</th><td><c:out value="${booking.source}"/> to <c:out value="${booking.destination}"/></td></tr>
              <tr><th>Journey Date</th><td><c:out value="${booking.journeyDate}"/></td></tr>
              <tr><th>Passengers</th><td><c:out value="${booking.passengerCount}"/></td></tr>
              <tr><th>Total Amount</th><td>₹ <fmt:formatNumber value="${booking.totalAmount}" minFractionDigits="2" maxFractionDigits="2" /></td></tr>
            </table>

            <h5 class="mt-4">Generated Tickets</h5>
            <c:choose>
              <c:when test="${empty tickets}">
                <div class="alert alert-warning">Tickets are not available right now. Please check in My Bookings.</div>
              </c:when>
              <c:otherwise>
                <div class="row">
                  <c:forEach var="t" items="${tickets}">
                    <div class="col-md-6 mb-3">
                      <div class="card border-success">
                        <div class="card-body">
                          <p class="mb-1"><b>Ticket No:</b> <c:out value="${t.pnrNo}"/></p>
                          <p class="mb-1"><b>Passenger:</b> <c:out value="${t.passengerName}"/></p>
                          <p class="mb-1"><b>Age:</b> <c:out value="${t.passengerAge}"/> | <b>Gender:</b> <c:out value="${t.passengerGender}"/></p>
                          <p class="mb-1"><b>Fare:</b> ₹ <fmt:formatNumber value="${t.fare}" minFractionDigits="2" maxFractionDigits="2" /></p>
                          <p class="mb-0"><b>Status:</b> <c:out value="${t.status}"/></p>
                        </div>
                      </div>
                    </div>
                  </c:forEach>
                </div>
              </c:otherwise>
            </c:choose>

            <div class="d-flex gap-2">
              <a class="btn btn-dark" href="<c:url value='/user/dashboard'/>">Go to Dashboard</a>
              <a class="btn btn-primary" href="<c:url value='/user/bookings/ticket?bookingId=${booking.bookingId}'/>">View Ticket</a>
              <a class="btn btn-primary" href="<c:url value='/user/bookings'/>">Go to My Bookings</a>
              <a class="btn btn-success" href="<c:url value='/home'/>">Search More Flights</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="../components/footer.jsp" />
</body>
</html>
