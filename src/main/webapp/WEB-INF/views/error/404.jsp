<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
   <meta charset="UTF-8">
   <meta name="viewport" content="width=device-width, initial-scale=1.0">
   <title>404 - Page Not Found</title>
   <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
   <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
   <div class="container mt-5">
       <div class="row justify-content-center">
           <div class="col-md-6 text-center">
               <h1 class="display-1">404</h1>
               <h2>Page Not Found</h2>
               <p class="lead">The page you are looking for does not exist.</p>
               <p class="text-muted mb-4">This could be due to:</p>
               <ul class="text-start text-muted mb-4">
                   <li>A mistyped URL</li>
                   <li>The page has been moved or deleted</li>
                   <li>The application is not properly deployed</li>
               </ul>
               <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Go to Homepage</a>
           </div>
       </div>
   </div>
   
   <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
