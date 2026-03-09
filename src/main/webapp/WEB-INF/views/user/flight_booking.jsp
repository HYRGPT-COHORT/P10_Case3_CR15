<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>Flight Booking</title>

  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

  <link href="https://fonts.googleapis.com/css?family=Poppins" rel="stylesheet" />

  <style type="text/css">
    body {
      font-family: 'Poppins', sans-serif;
      background: #f8f9fa;
    }

    .booking-wrapper {
      padding: 2.5rem 0;
    }

    .booking-hero {
      background: linear-gradient(120deg, #0d6efd 0%, #0b5ed7 100%);
      border-radius: 1rem;
      color: #ffffff;
      min-height: 100%;
      display: flex;
      flex-direction: column;
      justify-content: center;
      padding: 2rem;
      box-shadow: 0 10px 24px rgba(13, 110, 253, 0.2);
    }

    .booking-hero img {
      max-width: 220px;
      margin: 1.25rem auto 0;
      display: block;
      filter: drop-shadow(0 10px 20px rgba(0, 0, 0, 0.18));
    }

    .booking-card {
      border: 0;
      border-radius: 1rem;
      box-shadow: 0 8px 24px rgba(0, 0, 0, 0.08);
    }

    .booking-card .card-body {
      padding: 2rem;
    }

    .booking-title {
      font-size: 1.65rem;
      font-weight: 700;
      margin-bottom: 1.25rem;
    }

    .flight-pill {
      display: inline-block;
      margin-top: 0.35rem;
      padding: 0.3rem 0.7rem;
      border-radius: 50rem;
      background: #e9f2ff;
      color: #0d6efd;
      font-size: 0.9rem;
      font-weight: 600;
    }

    .form-control:focus, .form-select:focus {
      border-color: #2991db;
      box-shadow: 0 0 0 0.2rem rgba(41, 145, 219, 0.2);
      outline: none;
    }

    label { font-weight: 600; }

    .btn-book {
      min-width: 190px;
      font-weight: 600;
      padding: 0.65rem 1.2rem;
    }

    .action-wrap {
      display: flex;
      gap: 0.75rem;
      flex-wrap: wrap;
      justify-content: center;
      margin-top: 1rem;
    }
  </style>
</head>

<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />
  <c:set var="today" value="<%= java.time.LocalDate.now().toString() %>" />

  <div class="container booking-wrapper">
    <div class="row g-4 justify-content-center">
      <div class="col-lg-8">
        <div class="card booking-card">
          <div class="card-body">

            <div class="text-center mb-3">
              <div class="booking-title">Flight Booking</div>
              <c:if test="${not empty flightNo}">
                <span class="flight-pill">Flight No: <b>${flightNo}</b></span>
              </c:if>
            </div>

            <c:if test="${not empty errorMsg}">
              <p class="fs-4 text-center text-danger">${errorMsg}</p>
              <c:remove var="errorMsg" scope="session" />
            </c:if>

            <c:if test="${not empty succMsg}">
              <p class="fs-4 text-center text-success">${succMsg}</p>
              <c:remove var="succMsg" scope="session" />
            </c:if>

            <form:form cssClass="row g-3"
                       method="post"
                       modelAttribute="flightBooking"
                       action="${pageContext.request.contextPath}/user/flight/booking">

              <form:hidden path="flightNo" />

              <div class="col-md-12">
                <form:errors path="*" cssClass="fs-4 text-center text-danger" />
              </div>

              <div class="col-md-6">
                <label>Journey Date</label>
                <form:input path="journeyDate" type="date" cssClass="form-control" min="${today}" />
                <form:errors path="journeyDate" cssClass="text-danger" />
              </div>

              <div class="col-md-6">
                <label>Number of Passengers</label>
                <form:input path="passengers" type="number" min="1" cssClass="form-control" />
                <form:errors path="passengers" cssClass="text-danger" />
              </div>

              <div class="col-md-12">
                <div class="action-wrap">
                  <button type="submit" class="btn btn-success btn-book">Book Now</button>
                  <a class="btn btn-secondary btn-book" href="<c:url value='/user/dashboard'/>">Back to Dashboard</a>
                </div>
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