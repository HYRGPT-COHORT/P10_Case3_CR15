<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>User Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
  <jsp:include page="../components/navbar.jsp" />

  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-lg-7">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <h2 class="mb-2">User Dashboard</h2>
            <p class="mb-4">Welcome: <strong><c:out value="${sessionScope.userEmail}"/></strong></p>

            <div class="d-grid gap-3 d-md-flex">
              <a class="btn btn-primary btn-lg flex-fill" href="<c:url value='/user/bookings'/>">My Bookings</a>
              <a class="btn btn-success btn-lg flex-fill" href="<c:url value='/user/flights/search'/>">Search Flights</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <jsp:include page="../components/footer.jsp" />
</body>
</html>
