<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="container">
  <div class="row">
    <div class="column">
      <div class="signup-card card-body">
        <h2 class="main-heading">Search Flight Dashboard</h2>

        <form method="get" action="${pageContext.request.contextPath}/home">
          <label for="from" class="form-label">From</label>
          <input type="text" id="from" name="from" class="form-input" placeholder="Enter departure city" required />

          <label for="to" class="form-label">To</label>
          <input type="text" id="to" name="to" class="form-input" placeholder="Enter destination city" required />

          <button type="submit" class="submit-btn">Search Flight</button>
        </form>
      </div>
    </div>
  </div>
</div>
