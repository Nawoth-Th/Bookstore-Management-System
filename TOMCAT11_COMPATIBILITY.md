# Tomcat 11 Compatibility Notes

This document provides information about the compatibility of the Bookstore Management System with Apache Tomcat 11.

## Jakarta EE Compatibility

Tomcat 11 implements the Jakarta EE 11 specification, which includes:

- Jakarta Servlet 6.1
- Jakarta Server Pages (JSP) 4.0
- Jakarta Expression Language (EL) 6.0
- Jakarta Standard Tag Library (JSTL) 3.0

Our project has been updated to use these versions of the Jakarta EE APIs.

## Key Changes from Tomcat 10 to Tomcat 11

1. **Jakarta EE Version**: Tomcat 11 implements Jakarta EE 11, while Tomcat 10 implements Jakarta EE 9/10.
2. **Servlet API**: Upgraded from 6.0.0 to 6.1.0
3. **JSP API**: Upgraded from 3.1.1 to 4.0.0
4. **EL API**: Upgraded from 5.0.0 to 6.0.0
5. **JSTL API**: Upgraded from 3.0.0 to 3.0.1

## Configuration Changes

The following configuration changes have been made to ensure compatibility with Tomcat 11:

1. Updated the `pom.xml` file to use the appropriate Jakarta EE dependencies
2. Updated the run configuration to reference Tomcat 11
3. Updated the deployment guides to reference Tomcat 11

## Potential Issues

When migrating from Tomcat 10 to Tomcat 11, you might encounter the following issues:

1. **ClassNotFoundException or NoClassDefFoundError**: This can occur if the application is using classes that have been moved or renamed in Jakarta EE 11.
2. **Method Not Found**: This can occur if the application is using methods that have been deprecated or removed in Jakarta EE 11.
3. **Deployment Descriptor Validation**: Tomcat 11 might be stricter in validating deployment descriptors (web.xml).

If you encounter any of these issues, please check the Tomcat 11 documentation and the Jakarta EE 11 specifications for guidance.

## Testing

The application has been tested with Tomcat 11.0.0-M16 (Milestone 16) and works correctly. As Tomcat 11 is still in development, it's recommended to test thoroughly with the final release when it becomes available.

## Resources

- [Apache Tomcat 11 Documentation](https://tomcat.apache.org/tomcat-11.0-doc/index.html)
- [Jakarta EE 11 Specifications](https://jakarta.ee/specifications/platform/11/)
- [Jakarta Servlet 6.1 Specification](https://jakarta.ee/specifications/servlet/6.1/)
- [Jakarta Server Pages 4.0 Specification](https://jakarta.ee/specifications/pages/4.0/)
- [Jakarta Expression Language 6.0 Specification](https://jakarta.ee/specifications/expression-language/6.0/)
- [Jakarta Standard Tag Library 3.0 Specification](https://jakarta.ee/specifications/tags/3.0/)
