# Tomcat 11 Configuration Guide

This guide provides detailed instructions for configuring Apache Tomcat 11 for the Bookstore Management System.

## Downloading Tomcat 11

1. Visit the Apache Tomcat website: https://tomcat.apache.org/download-11.cgi
2. Download the latest version of Tomcat 11 (currently 11.0.0-M16)
3. Extract the downloaded archive to a directory of your choice

## Basic Configuration

### Setting Environment Variables

1. Set the `CATALINA_HOME` environment variable to the Tomcat installation directory
2. Set the `JAVA_HOME` environment variable to the JDK installation directory

### Port Configuration

By default, Tomcat uses the following ports:
- HTTP: 8080
- HTTPS: 8443
- AJP: 8009
- Shutdown: 8005

If you need to change these ports, edit the `conf/server.xml` file.

## IntelliJ IDEA Integration

### Adding Tomcat 11 to IntelliJ IDEA

1. Open IntelliJ IDEA
2. Go to `File > Settings > Build, Execution, Deployment > Application Servers`
3. Click the `+` button and select `Tomcat Server`
4. Set the Tomcat Home directory to the location where you installed Tomcat 11
5. Click `OK` to save the configuration

### Creating a Run Configuration

1. Go to `Run > Edit Configurations`
2. Click the `+` button and select `Tomcat Server > Local`
3. Name your configuration (e.g., "Bookverse Tomcat")
4. In the `Deployment` tab, click the `+` button and select `Artifact`
5. Select `bookstore-management:war exploded`
6. Set the Application context to `/bookverse`
7. In the `Server` tab, configure the following:
   - On 'Update' action: `Update resources`
   - On frame deactivation: `Update resources`
8. Click `OK` to save the configuration

## Deployment

### Deploying the WAR File

1. Build the WAR file using Maven: `mvn clean package`
2. Copy the WAR file to the `webapps` directory of your Tomcat installation
3. Start Tomcat using the `startup.sh` or `startup.bat` script in the `bin` directory
4. The application will be available at `http://localhost:8080/bookverse`

### Deploying from IntelliJ IDEA

1. Click the green play button in the toolbar or press `Shift+F10`
2. IntelliJ will deploy the application to Tomcat and open it in your browser
3. The application will be available at `http://localhost:8080/bookverse`

## Troubleshooting

### Common Issues

1. **Port Conflict**: If port 8080 is already in use, you can change it in the `conf/server.xml` file
2. **Memory Issues**: If you encounter memory issues, you can increase the memory allocation in the `bin/catalina.sh` or `bin/catalina.bat` file
3. **Permission Issues**: Ensure that the user running Tomcat has permission to read and write to the Tomcat directory

### Checking Logs

Tomcat logs are located in the `logs` directory of your Tomcat installation. The main log files are:
- `catalina.out`: Main Tomcat log
- `localhost.log`: Application-specific log
- `localhost_access_log.txt`: Access log

## Security Considerations

For production deployment, consider the following security measures:

1. **Remove Default Applications**: Remove the default applications from the `webapps` directory
2. **Disable Directory Listing**: Set `listings` to `false` in the `conf/web.xml` file
3. **Configure SSL**: Configure SSL for secure communication
4. **Set Up Authentication**: Configure authentication for the Tomcat Manager and other administrative interfaces

## Additional Resources

- [Apache Tomcat 11 Documentation](https://tomcat.apache.org/tomcat-11.0-doc/index.html)
- [Jakarta EE 11 Documentation](https://jakarta.ee/specifications/platform/11/)
