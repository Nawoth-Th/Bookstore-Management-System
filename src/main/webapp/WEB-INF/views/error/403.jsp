<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>403 - Access Denied</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
  <div class="container mt-5">
      <div class="row justify-content-center">
          <div class="col-md-6 text-center">
              <h1 class="display-1">403</h1>
              <h2>Access Denied</h2>
              <p class="lead">You don't have permission to access this resource.</p>
              <p class="text-muted mb-4">This could be due to:</p>
              <ul class="text-start text-muted mb-4">
                  <li>Insufficient privileges</li>
                  <li>You need to log in with an account that has the required permissions</li>
                  <li>The resource is restricted to specific users or roles</li>
              </ul>
              <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Go to Homepage</a>
          </div>
      </div>
  </div>
  
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
