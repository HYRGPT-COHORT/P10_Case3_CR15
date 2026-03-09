<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<c:url var="loginAction" value="/user/login" />

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <title>User login</title>

  <jsp:include page="../components/allcss.jsp" />

  <style>
    .txtmsgf { text-align:center; color:#dc3545; font-size:1.75rem; }
    .txtmsgs { text-align:center; color:#45dc35; font-size:1.75rem; }
    .field-err { color: #dc3545; font-size: 0.95rem; margin-top: 6px; display:block; }
    .page-title { text-align:center; margin: 0 0 20px 0; }
  </style>
</head>

<body>
  <jsp:include page="../components/navbar.jsp" />

  <div class="container">
    <div class="row">
      <div class="column">
        <div class="signup-card">
          <div class="card-body">

            <h1 class="main-heading page-title"><b>Login</b></h1>

            <c:if test="${not empty succMsg}">
              <p class="txtmsgs">${succMsg}</p>
              <c:remove var="succMsg" scope="session" />
            </c:if>

            <c:if test="${not empty errorMsg}">
              <p class="txtmsgf">${errorMsg}</p>
            </c:if>

            <form:form method="post" modelAttribute="loginForm" action="${loginAction}">
              <label class="form-label">Email address</label>
              <form:input path="email" type="email" cssClass="form-input"  />
              <form:errors path="email" cssClass="field-err" />

              <label class="form-label">Password</label>
              <form:password path="password" cssClass="form-input" />
              <form:errors path="password" cssClass="field-err" />
              
              <label class="form-label">Role</label>
			<form:select path="role" cssClass="form-input" >
  			<form:option value="USER" label="User" />
  			<form:option value="ADMIN" label="Admin" />
			</form:select>
			<form:errors path="role" cssClass="field-err" />

              <button type="submit" class="submit-btn">Login</button>

              <div style="margin-top:10px;">
                <span>Don’t have an account? </span>
				<a href="<c:url value='/user/signup'/>">Register here</a>
              </div>

              <div style="margin-top:10px;">
                <button type="reset" class="cancelbtn">Cancel</button>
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