<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Admin Dashboard</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

  <jsp:include page="navbar.jsp" />

  <div class="container py-5">
    <div class="row justify-content-center">
      <div class="col-lg-8">
        <div class="card shadow-sm">
          <div class="card-body p-4">
            <h2 class="mb-1">Admin Dashboard</h2>
            <p class="text-muted mb-2">Manage flights</p>
            <p class="mb-4">Welcome Admin: <strong><c:out value="${sessionScope.adminEmail}"/></strong></p>

            <div class="d-grid gap-3 d-md-flex">
              <a class="btn btn-success btn-lg flex-fill"
                 href="<c:url value='/admin/flights/add'/>">
                Add New Flight
              </a>

              <a class="btn btn-primary btn-lg flex-fill"
                 href="<c:url value='/admin/flights'/>">
                View Flights
              </a>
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