# Deployment Guide for Bookstore Management System

This guide provides detailed instructions for deploying the Bookstore Management System on Tomcat 11 using IntelliJ IDEA Ultimate Edition.

## Prerequisites

- Java Development Kit (JDK) 22
- Apache Tomcat 11.x
- IntelliJ IDEA Ultimate Edition
- Git

## Step 1: Clone the Repository

1. Open IntelliJ IDEA Ultimate Edition
2. Go to `File > New > Project from Version Control`
3. Enter the URL of your GitHub repository
4. Click `Clone`

## Step 2: Configure IntelliJ IDEA for Tomcat 11

1. **Configure Tomcat Server**:
   - Go to `File > Settings > Build, Execution, Deployment > Application Servers`
   - Click the `+` button and select `Tomcat Server`
   - Set the Tomcat Home directory to the location where you installed Tomcat 11
   - Click `OK` to save the configuration

2. **Configure Run Configuration**:
   - Go to `Run > Edit Configurations`
   - Click the `+` button and select `Tomcat Server > Local`
   - Name your configuration (e.g., "Bookverse Tomcat")
   - In the `Deployment` tab, click the `+` button and select `Artifact`
   - Select `bookstore-management:war exploded`
   - Set the Application context to `/bookverse`
   - In the `Server` tab, configure the following:
     - On 'Update' action: `Update resources`
     - On frame deactivation: `Update resources`
   - Click `OK` to save the configuration

## Step 3: Build and Deploy the Application

1. **Build the Project**:
   - Go to `Build > Build Project`

2. **Run the Setup Helper**:
   - Navigate to `src/main/java/com/bookstore/setup/SetupHelper.java`
   - Right-click on the file and select `Run 'SetupHelper.main()'`
   - This will initialize the data directory and create sample data

3. **Deploy the Application**:
   - Click the green play button in the toolbar or press `Shift+F10`
   - IntelliJ will deploy the application to Tomcat and open it in your browser

4. **Access the Application**:
   - Open your browser and navigate to `http://localhost:8080/bookverse`
   - Log in with one of the sample users:
     - Admin: username: `admin`, password: `admin123`
     - Customer: username: `john`, password: `john123`
     - Customer: username: `jane`, password: `jane123`

## Step 4: Git Operations

### Committing Changes

1. Make your changes to the code
2. Go to `VCS > Commit` (or press `Ctrl+K`)
3. Select the files you want to commit
4. Enter a commit message
5. Click `Commit`

### Pushing Changes to GitHub

1. Go to `VCS > Git > Push` (or press `Ctrl+Shift+K`)
2. Review the changes to be pushed
3. Click `Push`

### Creating a Branch

1. Go to `VCS > Git > Branches`
2. Click `New Branch`
3. Enter a name for the branch
4. Click `Create`

### Merging Branches

1. Go to `VCS > Git > Merge`
2. Select the branch you want to merge into the current branch
3. Click `Merge`

## Troubleshooting

### Application Fails to Start

1. Check the Tomcat logs in IntelliJ IDEA:
   - Go to the `Run` tool window
   - Look for error messages in the console

2. Verify that Tomcat is configured correctly:
   - Go to `File > Settings > Build, Execution, Deployment > Application Servers`
   - Ensure that the Tomcat Home directory is set correctly

3. Verify that the application context is set correctly:
   - Go to `Run > Edit Configurations`
   - In the `Deployment` tab, check that the Application context is set to `/bookverse`

### Data Files Not Found

1. Run the Setup Helper again:
   - Navigate to `src/main/java/com/bookstore/setup/SetupHelper.java`
   - Right-click on the file and select `Run 'SetupHelper.main()'`

2. Check the data directory:
   - The data directory is located at `<user.home>/bookstore_data/`
   - Verify that the directory exists and contains the data files

### Changes Not Reflected in the Browser

1. Rebuild the project:
   - Go to `Build > Rebuild Project`

2. Update the application:
   - Click the `Update` button in the toolbar
   - Select `Update resources` or `Update classes and resources`

3. Restart the application:
   - Click the `Restart` button in the toolbar
