# IntelliJ IDEA Configuration Guide for Bookverse

This guide provides detailed instructions for configuring IntelliJ IDEA Ultimate Edition for the Bookverse project.

## Project Import

### Importing from Version Control

1. Open IntelliJ IDEA Ultimate Edition
2. Go to `File > New > Project from Version Control`
3. Enter the URL of your GitHub repository
4. Click `Clone`

### Importing from Existing Sources

1. Open IntelliJ IDEA Ultimate Edition
2. Go to `File > Open`
3. Navigate to the project directory
4. Select the `pom.xml` file
5. Click `Open as Project`

## Maven Configuration

### Setting Up Maven

1. Go to `File > Settings > Build, Execution, Deployment > Build Tools > Maven`
2. Ensure that the Maven home directory is set correctly
3. Set the User settings file to your `settings.xml` file
4. Click `OK` to save the configuration

### Maven Tool Window

1. Open the Maven tool window by clicking on the Maven tab on the right side of the IDE
2. Expand the project node
3. Expand the Lifecycle node
4. Double-click on `clean` to clean the project
5. Double-click on `package` to build the project

## Tomcat 11 Configuration

### Adding Tomcat 11 to IntelliJ IDEA

1. Go to `File > Settings > Build, Execution, Deployment > Application Servers`
2. Click the `+` button and select `Tomcat Server`
3. Set the Tomcat Home directory to the location where you installed Tomcat 11
4. Click `OK` to save the configuration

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

## Project Structure

### Setting Up Project Structure

1. Go to `File > Project Structure`
2. In the `Project` tab, ensure that the Project SDK is set to JDK 22
3. In the `Modules` tab, ensure that the Language level is set to 22
4. In the `Artifacts` tab, ensure that the `bookstore-management:war exploded` artifact is configured correctly
5. Click `OK` to save the configuration

## Run/Debug Configuration

### Running the Application

1. Select the "Bookverse Tomcat" configuration from the dropdown in the toolbar
2. Click the green play button or press `Shift+F10` to run the application
3. IntelliJ will deploy the application to Tomcat and open it in your browser
4. The application will be available at `http://localhost:8080/bookverse`

### Debugging the Application

1. Set breakpoints in your code by clicking in the gutter next to the line numbers
2. Select the "Bookverse Tomcat" configuration from the dropdown in the toolbar
3. Click the green debug button or press `Shift+F9` to debug the application
4. IntelliJ will deploy the application to Tomcat and open it in your browser
5. When the execution reaches a breakpoint, the debugger will pause the execution

## Code Style

### Setting Up Code Style

1. Go to `File > Settings > Editor > Code Style`
2. Select `Java` from the list
3. Configure the code style according to your preferences
4. Click `OK` to save the configuration

## Version Control

### Setting Up Version Control

1. Go to `File > Settings > Version Control`
2. Ensure that the project root directory is registered in the `Directory Mappings` tab
3. Configure the version control settings according to your preferences
4. Click `OK` to save the configuration

## Plugins

### Recommended Plugins

1. **Maven Helper**: Provides additional Maven integration features
2. **Tomcat and TomEE Integration**: Enhances Tomcat integration
3. **Jakarta EE: Web, Persistence, Validation**: Provides support for Jakarta EE APIs
4. **Database Navigator**: Provides database integration features
5. **Git Integration**: Enhances Git integration

## Troubleshooting

### Common Issues

1. **Cannot resolve symbol**: Ensure that the Maven dependencies are correctly imported
2. **Cannot run Tomcat**: Ensure that Tomcat is correctly configured
3. **Cannot deploy application**: Ensure that the artifact is correctly configured
4. **Cannot connect to database**: Ensure that the database connection is correctly configured

### Logs

IntelliJ IDEA logs are located in the following directory:
- Windows: `%USERPROFILE%\.IntelliJIdea<version>\system\log`
- macOS: `~/Library/Logs/IntelliJIdea<version>`
- Linux: `~/.IntelliJIdea<version>/system/log`

## Additional Resources

- [IntelliJ IDEA Documentation](https://www.jetbrains.com/idea/documentation/)
- [Apache Tomcat 11 Documentation](https://tomcat.apache.org/tomcat-11.0-doc/index.html)
- [Jakarta EE 11 Documentation](https://jakarta.ee/specifications/platform/11/)
