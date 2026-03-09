<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>View Ticket</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />

  <div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <h2 class="mb-0">Ticket Details</h2>
      <a class="btn btn-outline-secondary" href="<c:url value='/user/bookings'/>">Back to My Bookings</a>
    </div>

    <div class="card shadow-sm mb-4">
      <div class="card-body">
        <p><b>Booking ID:</b> <c:out value="${booking.bookingId}"/></p>
        <p><b>Flight No:</b> <c:out value="${booking.flightNo}"/></p>
        <p><b>Route:</b> <c:out value="${booking.source}"/> to <c:out value="${booking.destination}"/></p>
        <p><b>Journey Date:</b> <c:out value="${booking.journeyDate}"/></p>
        <p><b>Total Amount:</b> ₹ <fmt:formatNumber value="${booking.totalAmount}" minFractionDigits="2" maxFractionDigits="2" /></p>
        <p><b>Status:</b> <c:out value="${booking.status}"/></p>
      </div>
    </div>

    <h5>Generated Tickets (<c:out value="${booking.passengerCount}"/>)</h5>
    <c:choose>
      <c:when test="${empty tickets}">
        <div class="alert alert-warning">No generated tickets found for this booking.</div>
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
                  <p class="mb-0"><b>Flight:</b> <c:out value="${booking.flightNo}"/></p>
                </div>
              </div>
            </div>
          </c:forEach>
        </div>
      </c:otherwise>
    </c:choose>
  </div>

  <jsp:include page="../components/footer.jsp" />
</body>
</html>
