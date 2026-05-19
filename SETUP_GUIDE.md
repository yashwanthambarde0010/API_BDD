# Setup Guide for API Automation Framework

This guide will help you set up the API Automation Framework on your local machine for development and testing.

## Table of Contents

1. [System Requirements](#system-requirements)
2. [Installation Steps](#installation-steps)
3. [Database Setup](#database-setup)
4. [IDE Configuration](#ide-configuration)
5. [Running First Test](#running-first-test)
6. [Common Issues & Solutions](#common-issues--solutions)

---

## System Requirements

### Required Software

| Software | Version | Download |
|----------|---------|----------|
| Java | 11+ | https://www.oracle.com/java/technologies/downloads/ |
| Maven | 3.6+ | https://maven.apache.org/download.cgi |
| Git | Latest | https://git-scm.com/downloads |
| Docker | Latest | https://www.docker.com/products/docker-desktop |

### Optional but Recommended

- IntelliJ IDEA (Community or Ultimate)
- Postman (for manual API testing)
- DBeaver (for database management)

### Minimum Hardware

- RAM: 8GB
- Storage: 10GB
- Processor: Intel i5 or equivalent

---

## Installation Steps

### 1. Clone the Repository

```bash
# Navigate to your projects directory
cd C:\Projects  # or project directory of your choice

# Clone the repository
git clone https://github.com/your-org/api-automation-framework.git
cd api-automation-framework
```

### 2. Verify Java Installation

```bash
# Check if Java is installed
java -version

# You should see output like:
# openjdk version "11.0.15" 2022-08-09
# OpenJDK Runtime Environment (build 11.0.15+10-post-Ubuntu-0ubuntu0.20.04.1)
```

If Java is not installed:

**Windows**:
```bash
# Download from Oracle or use choco
choco install openjdk11
```

**macOS**:
```bash
brew install openjdk@11
```

**Linux (Ubuntu/Debian)**:
```bash
sudo apt-get install openjdk-11-jdk
```

### 3. Verify Maven Installation

```bash
# Check if Maven is installed
mvn -version

# You should see output like:
# Apache Maven 3.8.1
# Maven home: C:\Program Files\Apache\maven-3.8.1
```

If Maven is not installed:

**Windows**:
```bash
# Download from Maven website and set MAVEN_HOME
choco install maven
```

**macOS**:
```bash
brew install maven
```

**Linux (Ubuntu/Debian)**:
```bash
sudo apt-get install maven
```

### 4. Set Environment Variables (Windows)

```bash
# Set JAVA_HOME
setx JAVA_HOME "C:\Program Files\Java\jdk-11.0.15"

# Set MAVEN_HOME
setx MAVEN_HOME "C:\Program Files\Apache\maven-3.8.1"

# Add to PATH
setx PATH "%PATH%;%JAVA_HOME%\bin;%MAVEN_HOME%\bin"

# Verify
echo %JAVA_HOME%
echo %MAVEN_HOME%
```

### 5. Clone and Build the Framework

```bash
# Navigate to project
cd api-automation-framework

# Clean and build
mvn clean install

# You should see: BUILD SUCCESS
```

---

## Database Setup

### Option 1: Using Docker (Recommended)

```bash
# Ensure Docker is running, then:
docker-compose up -d

# Verify all services are running
docker-compose ps

# You should see:
# Container              Status
# api_test_db_mysql      Up
# api_test_db_postgres   Up
# api_test_cache         Up
```

### Option 2: Manual MySQL Setup

**Windows**:
```bash
# Download MySQL from: https://dev.mysql.com/downloads/mysql/
# Install and configure the service
# During installation, set root password: root

# Verify connection
mysql -h localhost -u root -p
# Enter password: root
```

**macOS**:
```bash
brew install mysql@8.0
brew services start mysql@8.0

# Set password
mysql -u root
# mysql> ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
```

**Linux (Ubuntu)**:
```bash
sudo apt-get install mysql-server
sudo mysql_secure_installation
```

### Initialize Database Schema

```bash
# Connect to MySQL
mysql -h localhost -u root -p root

# Run the SQL script
mysql -h localhost -u root -p root < sql-init/01-init.sql

# Verify tables
mysql -h localhost -u root -proot -e "USE api_test_db; SHOW TABLES;"
```

---

## IDE Configuration

### IntelliJ IDEA

**Step 1**: Open Project
```
File → Open → Select api-automation-framework directory
```

**Step 2**: Configure Java SDK
```
File → Project Structure → Project Settings → Project
→ Select Java 11 from dropdown
→ OK
```

**Step 3**: Enable Lombok (if using)
```
Settings → Plugins → Install Lombok Plugin
Settings → Build, Execution, Deployment → Compiler → Annotation Processors
→ Enable Annotation Processing
```

**Step 4**: Configure Maven
```
Settings → Build, Execution, Deployment → Build Tools → Maven
→ Maven Home path: Set your Maven installation path
→ OK
```

### Eclipse

**Step 1**: Import Project
```
File → Import → Existing Maven Projects
→ Browse to api-automation-framework → Finish
```

**Step 2**: Configure Java Version
```
Right-click Project → Properties → Java Build Path
→ Set Compiler Compliance Level to 11
```

---

## Running First Test

### 1. Run All Tests Using Maven

```bash
# Development environment
mvn test -Denv=dev

# QA environment
mvn test -Denv=qa

# With output
mvn test -Denv=dev -X
```

### 2. Run Specific Test Scenario

```bash
# Run only "Dummy API Test" feature
mvn test -Denv=dev -Dcucumber.filter.name="Dummy API Test"

# Run only @api tagged scenarios
mvn test -Denv=dev -Dcucumber.filter.tags="@api"
```

### 3. View Test Reports

```bash
# After tests complete, open report in browser
open target/reports/extent-reports.html  # macOS
start target/reports/extent-reports.html # Windows
```

### 4. View Logs

```bash
# Check test logs
cat target/logs/api_framework.log

# Follow logs in real-time (Linux/macOS)
tail -f target/logs/api_framework.log

# Follow logs PowerShell (Windows)
Get-Content target/logs/api_framework.log -Wait -Tail 20
```

---

## Project Structure Overview

After setup, your project structure should look like:

```
api-automation-framework/
├── src/
│   ├── main/java/com/apiframework/
│   │   ├── client/          # API client classes
│   │   └── utilities/       # Reusable utilities
│   ├── main/resources/      # Configuration files
│   └── test/
│       ├── java/com/apiframework/
│       │   ├── stepdefinitions/  # Cucumber steps
│       │   ├── runners/          # Test runners
│       │   └── hooks/            # Test hooks
│       └── resources/features/   # Cucumber feature files
├── target/
│   ├── reports/    # Test reports
│   └── logs/       # Test logs
├── pom.xml         # Maven configuration
└── docker-compose.yml # Database setup
```

---

## First Test Execution

### Recommended Workflow

```bash
# Step 1: Verify environment
java -version
mvn -version

# Step 2: Navigate to project
cd api-automation-framework

# Step 3: Build project
mvn clean install

# Step 4: Run tests
mvn test -Denv=dev

# Step 5: Check reports
# Open target/reports/extent-reports.html in browser
```

---

## Common Issues & Solutions

### Issue: "Maven is not recognized"

**Solution**:
```bash
# Check if Maven is in PATH
echo %PATH%  # Windows
echo $PATH   # Linux/macOS

# If not, add Maven bin to PATH
setx PATH "%PATH%;C:\Program Files\Apache\maven-3.8.1\bin"  # Windows

# Restart terminal and verify
mvn -version
```

### Issue: "JAVA_HOME is not set"

**Solution (Windows)**:
```bash
setx JAVA_HOME "C:\Program Files\Java\jdk-11.0.15"

# Verify
echo %JAVA_HOME%

# Restart terminal
```

### Issue: "Cannot find database"

**Solution**:
```bash
# Verify MySQL is running
mysql -h localhost -u root -p root -e "SELECT 1"

# If error, start MySQL service
# Windows: Services → MySQL → Start
# macOS: brew services start mysql@8.0
# Linux: sudo systemctl start mysql
```

### Issue: "BUILD FAILURE" during Maven build

**Solution**:
```bash
# Clear Maven cache
mvn clean
rmdir /s %USERPROFILE%\.m2\repository\  # Windows
rm -rf ~/.m2/repository/                 # Linux/macOS

# Rebuild
mvn clean install -U
```

### Issue: "Test fails with connection timeout"

**Solution**:
```bash
# Increase timeout in config_dev.properties
api.timeout=60

# Or check if API endpoint is accessible
ping https://jsonplaceholder.typicode.com
```

### Issue: "ExtentReports not generated"

**Verify**:
- Check target/reports/ directory exists
- Verify config: report.extent.enabled=true
- Check file permissions

```bash
# Create reports directory if missing
mkdir -p target/reports
mkdir -p target/logs
```

---

## Next Steps

After successful setup:

1. **Read Framework Documentation**: Review `README.md`
2. **Explore Feature Files**: Read `src/test/resources/features/`
3. **Review Utilities**: Study classes in `src/main/java/com/apiframework/utilities/`
4. **Create Your First Test**: Add scenarios to feature files
5. **Implement Steps**: Write step definitions for your tests

---

## Getting Help

- **Documentation**: See [README.md](README.md)
- **Issues**: Check [GitHub Issues](https://github.com/your-org/api-automation-framework/issues)
- **Email**: support@example.com
- **Slack**: #api-framework-testing

---

**Happy Testing! 🚀**

