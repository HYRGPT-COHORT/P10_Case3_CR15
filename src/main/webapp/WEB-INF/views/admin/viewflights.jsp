<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>View Flights</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <jsp:include page="navbar.jsp" />
  <c:set var="today" value="<%= java.time.LocalDate.now() %>" />

  <div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-3">
      <div>
        <h2 class="mb-0">View Flights</h2>
        <div class="text-muted">All available flights</div>
      </div>
      <div class="d-flex gap-2">
        <a class="btn btn-success" href="<c:url value='/admin/flights/add'/>">Add New Flight</a>
        <a class="btn btn-outline-secondary" href="<c:url value='/admin/dashboard'/>">Back</a>
      </div>
    </div>

    <c:if test="${not empty succMsg}">
      <div class="alert alert-success">${succMsg}</div>
      <c:remove var="succMsg" scope="session"/>
    </c:if>
    <c:if test="${not empty errorMsg}">
      <div class="alert alert-danger">${errorMsg}</div>
      <c:remove var="errorMsg" scope="session"/>
    </c:if>

    <ul class="nav nav-tabs" id="journeyTabs" role="tablist">
      <li class="nav-item" role="presentation">
        <button class="nav-link active" id="upcoming-tab" data-bs-toggle="tab" data-bs-target="#upcoming" type="button" role="tab" aria-controls="upcoming" aria-selected="true">
          Upcoming Journeys
        </button>
      </li>
      <li class="nav-item" role="presentation">
        <button class="nav-link" id="completed-tab" data-bs-toggle="tab" data-bs-target="#completed" type="button" role="tab" aria-controls="completed" aria-selected="false">
          Completed Journeys
        </button>
      </li>
    </ul>

    <div class="tab-content" id="journeyTabsContent">
      <div class="tab-pane fade show active" id="upcoming" role="tabpanel" aria-labelledby="upcoming-tab" tabindex="0">
        <div class="card shadow-sm border-top-0 rounded-0 rounded-bottom">
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-striped table-hover mb-0 align-middle">
                <thead class="table-dark">
                  <tr>
                    <th>Flight No</th>
                    <th>Journey Date</th>
                    <th>Total Passengers</th>
                    <th>Total Bookings</th>
                    <th class="text-end">Total Revenue</th>
                    <th>Days Until Journey</th>
                  </tr>
                </thead>
                <tbody>
                  <c:choose>
                    <c:when test="${empty upcomingJourneySummaries}">
                      <tr><td colspan="6" class="text-center py-4 text-muted">No upcoming journeys with bookings found.</td></tr>
                    </c:when>
                    <c:otherwise>
                      <c:forEach var="j" items="${upcomingJourneySummaries}">
                      <tr>
                        <td><b><c:out value="${j.flightNo}"/></b></td>
                        <td><c:out value="${j.journeyDate}"/></td>
                        <td><c:out value="${j.totalPassengers}"/></td>
                        <td><c:out value="${j.totalBookings}"/></td>
                        <td class="text-end">₹ <fmt:formatNumber value="${j.totalRevenue}" minFractionDigits="2" maxFractionDigits="2" /></td>
                        <td><c:out value="${j.daysUntilJourney}"/></td>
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

      <div class="tab-pane fade" id="completed" role="tabpanel" aria-labelledby="completed-tab" tabindex="0">
        <div class="card shadow-sm border-top-0 rounded-0 rounded-bottom">
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-striped table-hover mb-0 align-middle">
                <thead class="table-dark">
                  <tr>
                    <th>Booking ID</th>
                    <th>User ID</th>
                    <th>Flight No</th>
                    <th>From</th>
                    <th>To</th>
                    <th>Journey Date</th>
                    <th>Passengers</th>
                    <th class="text-end">Total Amount</th>
                    <th>Status</th>
                  </tr>
                </thead>
                <tbody>
                  <c:set var="completedCount" value="0" />
                  <c:forEach var="j" items="${journeys}">
                    <c:if test="${j.journeyDate lt today}">
                      <c:set var="completedCount" value="${completedCount + 1}" />
                      <tr>
                        <td><c:out value="${j.bookingId}"/></td>
                        <td><c:out value="${j.userId}"/></td>
                        <td><b><c:out value="${j.flightNo}"/></b></td>
                        <td><c:out value="${j.source}"/></td>
                        <td><c:out value="${j.destination}"/></td>
                        <td><c:out value="${j.journeyDate}"/></td>
                        <td><c:out value="${j.passengerCount}"/></td>
                        <td class="text-end">₹ <fmt:formatNumber value="${j.totalAmount}" minFractionDigits="2" maxFractionDigits="2" /></td>
                        <td><span class="badge text-bg-secondary">COMPLETED</span></td>
                      </tr>
                    </c:if>
                  </c:forEach>
                  <c:if test="${completedCount eq 0}">
                    <tr>
                      <td colspan="9" class="text-center py-4 text-muted">No completed journeys found.</td>
                    </tr>
                  </c:if>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </div>
    </div>

  </div>

  <jsp:include page="../components/footer.jsp" />

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>