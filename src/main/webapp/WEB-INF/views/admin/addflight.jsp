<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Add Flight</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <jsp:include page="navbar.jsp" />

  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-lg-8">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <div class="d-flex justify-content-between align-items-center mb-3">
              <h2 class="mb-0">Add Flight</h2>
              <a class="btn btn-outline-secondary" href="<c:url value='/admin/dashboard'/>">Back</a>
            </div>

            <%-- Optional messages --%>
            <c:if test="${not empty succMsg}">
              <div class="alert alert-success">${succMsg}</div>
              <c:remove var="succMsg" scope="session"/>
            </c:if>
            <c:if test="${not empty errorMsg}">
              <div class="alert alert-danger">${errorMsg}</div>
              <c:remove var="errorMsg" scope="session"/>
            </c:if>

            <%-- Backing bean name assumed: model.addAttribute("flight", new Flight()); --%>
            <form:form method="post"
                       modelAttribute="flight"
                       action="${pageContext.request.contextPath}/admin/flights/add">

              <div class="mb-3">
                <label class="form-label">Flight No</label>
                <form:input path="flightNo" cssClass="form-control" placeholder="e.g., AI-101"/>
                <form:errors path="flightNo" cssClass="text-danger"/>
              </div>

              <div class="row g-3">
                <div class="col-md-6">
                  <label class="form-label">From</label>
                  <form:input path="source" cssClass="form-control" placeholder="e.g., NYC"/>
                  <form:errors path="source" cssClass="text-danger"/>
                </div>

                <div class="col-md-6">
                  <label class="form-label">To</label>
                  <form:input path="destination" cssClass="form-control" placeholder="e.g., SFO"/>
                  <form:errors path="destination" cssClass="text-danger"/>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Departure Time</label>
                  <form:input path="departureTime" type="time" cssClass="form-control"/>
                  <form:errors path="departureTime" cssClass="text-danger"/>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Arrival Time</label>
                  <form:input path="arrivalTime" type="time" cssClass="form-control"/>
                  <form:errors path="arrivalTime" cssClass="text-danger"/>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Fare</label>
                  <form:input path="fare" type="number" step="0.01" min="0" cssClass="form-control" placeholder="e.g., 199.99"/>
                  <form:errors path="fare" cssClass="text-danger"/>
                </div>

                <div class="col-md-6">
                  <label class="form-label">Seats</label>
                  <form:input path="seats" type="number" min="1" cssClass="form-control" placeholder="e.g., 180"/>
                  <form:errors path="seats" cssClass="text-danger"/>
                </div>
              </div>

              <div class="mt-4 d-grid d-md-flex gap-2">
                <button type="submit" class="btn btn-success btn-lg">Save Flight</button>
                <a class="btn btn-primary btn-lg" href="<c:url value='/admin/flights'/>">View Flights</a>
              </div>

            </form:form>

          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="../components/footer.jsp" />

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>