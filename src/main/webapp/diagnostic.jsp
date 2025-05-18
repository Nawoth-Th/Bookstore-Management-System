<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.io.*, jakarta.servlet.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Diagnostic Page - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container py-5">
        <h1>BOOKverse Diagnostic Page</h1>
        
        <div class="card mb-4">
            <div class="card-header">
                <h2 class="card-title h5 mb-0">Application Information</h2>
            </div>
            <div class="card-body">
                <p><strong>Context Path:</strong> <%= request.getContextPath() %></p>
                <p><strong>Servlet Path:</strong> <%= request.getServletPath() %></p>
                <p><strong>Request URI:</strong> <%= request.getRequestURI() %></p>
                <p><strong>Server Info:</strong> <%= application.getServerInfo() %></p>
                <p><strong>Servlet API Version:</strong> <%= application.getMajorVersion() %>.<%= application.getMinorVersion() %></p>
            </div>
        </div>
        
        <div class="card mb-4">
            <div class="card-header">
                <h2 class="card-title h5 mb-0">Available Servlets</h2>
            </div>
            <div class="card-body">
                <ul>
                    <li><a href="<%= request.getContextPath() %>/books">BookServlet (/books)</a></li>
                    <li><a href="<%= request.getContextPath() %>/login">LoginServlet (/login)</a></li>
                    <li><a href="<%= request.getContextPath() %>/register">RegisterServlet (/register)</a></li>
                    <li><a href="<%= request.getContextPath() %>/cart">CartServlet (/cart)</a></li>
                    <li><a href="<%= request.getContextPath() %>/orders">OrderServlet (/orders)</a></li>
                    <li><a href="<%= request.getContextPath() %>/admin/dashboard">AdminServlet (/admin/*)</a></li>
                    <li><a href="<%= request.getContextPath() %>/reviews">ReviewServlet (/reviews)</a></li>
                    <li><a href="<%= request.getContextPath() %>/category/all">CategoryServlet (/category/*)</a></li>
                    <li><a href="<%= request.getContextPath() %>/new">NewBooksServlet (/new)</a></li>
                    <li><a href="<%= request.getContextPath() %>/top">TopBooksServlet (/top)</a></li>
                    <li><a href="<%= request.getContextPath() %>/profile/overview">UserProfileServlet (/profile/*)</a></li>
                </ul>
            </div>
        </div>
        
        <div class="card mb-4">
            <div class="card-header">
                <h2 class="card-title h5 mb-0">System Properties</h2>
            </div>
            <div class="card-body">
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Property</th>
                            <th>Value</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>java.version</td>
                            <td><%= System.getProperty("java.version") %></td>
                        </tr>
                        <tr>
                            <td>java.vendor</td>
                            <td><%= System.getProperty("java.vendor") %></td>
                        </tr>
                        <tr>
                            <td>os.name</td>
                            <td><%= System.getProperty("os.name") %></td>
                        </tr>
                        <tr>
                            <td>user.dir</td>
                            <td><%= System.getProperty("user.dir") %></td>
                        </tr>
                        <tr>
                            <td>catalina.home</td>
                            <td><%= System.getProperty("catalina.home") %></td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
        
        <div class="card">
            <div class="card-header">
                <h2 class="card-title h5 mb-0">Request Headers</h2>
            </div>
            <div class="card-body">
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>Header</th>
                            <th>Value</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            Enumeration<String> headerNames = request.getHeaderNames();
                            while (headerNames.hasMoreElements()) {
                                String headerName = headerNames.nextElement();
                                String headerValue = request.getHeader(headerName);
                        %>
                        <tr>
                            <td><%= headerName %></td>
                            <td><%= headerValue %></td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
