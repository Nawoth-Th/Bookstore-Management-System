<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
   <meta charset="UTF-8">
   <meta name="viewport" content="width=device-width, initial-scale=1.0">
   <title>Login - BOOKverse</title>
   <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
   <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/modern-styles.css">
</head>
<body>
   <jsp:include page="common/header.jsp" />
   
   <div class="container py-5">
       <div class="row justify-content-center">
           <div class="col-md-6 col-lg-5">
               <div class="card">
                   <div class="card-body p-4 p-md-5">
                       <h1 class="text-center mb-4">Welcome Back</h1>
                       
                       <c:if test="${not empty error}">
                           <div class="alert alert-danger" role="alert">
                               <i class="bi bi-exclamation-triangle-fill me-2"></i>${error}
                           </div>
                       </c:if>
                       
                       <c:if test="${not empty success}">
                           <div class="alert alert-success" role="alert">
                               <i class="bi bi-check-circle-fill me-2"></i>${success}
                           </div>
                       </c:if>
                       
                       <form action="${pageContext.request.contextPath}/login" method="post">
                           <div class="form-group mb-3">
                               <label for="username" class="form-label">Username</label>
                               <div class="input-group">
                                   <span class="input-group-text"><i class="bi bi-person"></i></span>
                                   <input type="text" class="form-control" id="username" name="username" required>
                               </div>
                           </div>
                           
                           <div class="form-group mb-4">
                               <label for="password" class="form-label">Password</label>
                               <div class="input-group">
                                   <span class="input-group-text"><i class="bi bi-lock"></i></span>
                                   <input type="password" class="form-control" id="password" name="password" required>
                               </div>
                           </div>
                           
                           <div class="d-flex justify-content-between align-items-center mb-4">
                               <div class="form-check">
                                   <input class="form-check-input" type="checkbox" id="remember" name="remember">
                                   <label class="form-check-label" for="remember">
                                       Remember me
                                   </label>
                               </div>
                               
                               <a href="#" class="text-decoration-none">Forgot password?</a>
                           </div>
                           
                           <button type="submit" class="btn btn-primary btn-lg w-100 mb-3">Log in</button>
                       </form>
                       
                       <div class="text-center mt-4">
                           <p>Don't have an account? <a href="${pageContext.request.contextPath}/register" class="text-decoration-none fw-bold">Register</a></p>
                       </div>
                   </div>
               </div>
           </div>
       </div>
   </div>
   
   <jsp:include page="common/footer.jsp" />
</body>
</html>
