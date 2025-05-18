# Troubleshooting 404 Errors in BOOKverse

If you're seeing a 404 error when accessing the BOOKverse application, follow these steps to diagnose and fix the issue:

## 1. Check Tomcat Deployment

First, verify that the application is properly deployed in Tomcat:

1. Open the Tomcat Web Application Manager (usually at http://localhost:8080/manager/html)
2. Check if the BOOKverse application is listed and running
3. If not, redeploy the application

## 2. Check Context Path

Ensure the context path is correctly set:

1. Open `src/main/webapp/META-INF/context.xml`
2. Verify that the path attribute is set to `/bookverse`
3. If you change this file, you need to redeploy the application

## 3. Check Servlet Mappings

Ensure the servlet mappings are correct:

1. Open `src/main/java/com/bookstore/controller/BookServlet.java`
2. Verify that the `@WebServlet` annotation is set to `/books`
3. If you change this file, you need to rebuild and redeploy the application

## 4. Check Web.xml

Ensure the web.xml file is correctly configured:

1. Open `src/main/webapp/WEB-INF/web.xml`
2. Verify that the welcome file is set to `index.jsp`
3. Verify that the error pages are correctly configured
4. If you change this file, you need to redeploy the application

## 5. Check Index.jsp

Ensure the index.jsp file correctly redirects to the books page:

1. Open `src/main/webapp/index.jsp`
2. Verify that it redirects to `${pageContext.request.contextPath}/books`
3. If you change this file, you need to redeploy the application

## 6. Check Tomcat Logs

Check the Tomcat logs for any errors:

1. Open the Tomcat logs directory (usually `TOMCAT_HOME/logs`)
2. Check `catalina.out` and `localhost.log` for any errors
3. Look for exceptions or error messages related to the BOOKverse application

## 7. Restart Tomcat

Sometimes, simply restarting Tomcat can fix deployment issues:

1. Stop Tomcat
2. Delete the contents of the `TOMCAT_HOME/work` directory
3. Start Tomcat

## 8. Rebuild and Redeploy

If all else fails, try rebuilding and redeploying the application:

1. Clean the project: `mvn clean`
2. Build the project: `mvn package`
3. Deploy the WAR file to Tomcat

## 9. Check URL

Make sure you're using the correct URL:

- The correct URL should be: `http://localhost:8080/bookverse/books`
- If you've changed the context path, adjust the URL accordingly
