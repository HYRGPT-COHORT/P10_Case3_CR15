<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Add Passenger</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />

  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-lg-7">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <h2 class="mb-3">Add Passenger Details</h2>
            <p class="text-muted">Flight: <b><c:out value="${bookingDraft.flightNo}"/></b> | Passengers: <b><c:out value="${bookingDraft.passengers}"/></b></p>

            <form:form method="post" modelAttribute="passengerForm" action="${pageContext.request.contextPath}/user/passenger/add">
              <form:errors path="*" cssClass="text-danger"/>

              <c:forEach var="p" items="${passengerForm.passengers}" varStatus="status">
                <div class="border rounded p-3 mb-3">
                  <h5 class="mb-3">Passenger <c:out value="${status.index + 1}"/></h5>

                  <div class="mb-3">
                    <label class="form-label">Passenger Name</label>
                    <form:input path="passengers[${status.index}].passengerName" cssClass="form-control"/>
                    <form:errors path="passengers[${status.index}].passengerName" cssClass="text-danger"/>
                  </div>

                  <div class="mb-3">
                    <label class="form-label">Passenger Email</label>
                    <form:input path="passengers[${status.index}].passengerEmail" cssClass="form-control"/>
                    <form:errors path="passengers[${status.index}].passengerEmail" cssClass="text-danger"/>
                  </div>

                  <div class="mb-3">
                    <label class="form-label">Passenger Phone</label>
                    <form:input path="passengers[${status.index}].passengerPhone" cssClass="form-control"/>
                    <form:errors path="passengers[${status.index}].passengerPhone" cssClass="text-danger"/>
                  </div>

                  <div class="mb-3">
                    <label class="form-label">Passenger Age</label>
                    <form:input path="passengers[${status.index}].passengerAge" type="number" min="1" cssClass="form-control"/>
                    <form:errors path="passengers[${status.index}].passengerAge" cssClass="text-danger"/>
                  </div>

                  <div class="mb-3">
                    <label class="form-label">Passenger Gender</label>
                    <form:select path="passengers[${status.index}].passengerGender" cssClass="form-control">
                      <form:option value="" label="-- Select Gender --"/>
                      <form:option value="MALE" label="MALE"/>
                      <form:option value="FEMALE" label="FEMALE"/>
                      <form:option value="OTHER" label="OTHER"/>
                    </form:select>
                    <form:errors path="passengers[${status.index}].passengerGender" cssClass="text-danger"/>
                  </div>
                </div>
              </c:forEach>

              <div class="d-grid">
                <button class="btn btn-success btn-lg" type="submit">Complete Booking</button>
              </div>
            </form:form>
          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="../components/footer.jsp" />
</body>
</html>
