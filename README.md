# API Automation Framework

## Industrial-Grade REST API Testing Framework with BDD

A comprehensive, production-ready API automation framework built with **Java**, **Maven**, **RestAssured**, **Cucumber**, **TestNG**, and **ExtentReports**.

---

## 📋 Table of Contents

1. [Overview](#overview)
2. [Framework Architecture](#framework-architecture)
3. [Features](#features)
4. [Prerequisites](#prerequisites)
5. [Installation](#installation)
6. [Project Structure](#project-structure)
7. [Configuration](#configuration)
8. [Usage](#usage)
9. [Running Tests](#running-tests)
10. [Reports](#reports)
11. [Database Integration](#database-integration)
12. [BDD with Cucumber](#bdd-with-cucumber)
13. [Utilities Reference](#utilities-reference)
14. [CI/CD Integration](#cicd-integration)
15. [Best Practices](#best-practices)
16. [Troubleshooting](#troubleshooting)

---

## Overview

This framework provides a complete, modular solution for API testing with:

- ✅ RESTful API testing (GET, POST, PUT, DELETE, PATCH)
- ✅ BDD-driven scenarios with Cucumber
- ✅ Database validation and comparison
- ✅ Data-driven testing (JSON, Excel, CSV)
- ✅ Centralized logging with Log4j2
- ✅ Professional reporting (ExtentReports & Allure)
- ✅ Multi-environment support (dev, QA, prod)
- ✅ Connection pooling with HikariCP
- ✅ Parameterized queries for SQL injection prevention
- ✅ Parallel test execution
- ✅ CI/CD ready (Jenkins, GitHub Actions)

---

## Framework Architecture

```
┌─────────────────────────────────────────┐
│          Test Layer (BDD)               │
│  ├─ Feature Files (.feature)            │
│  ├─ Step Definitions                    │
│  └─ Test Runner (ApiTestRunner)         │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│      Client Layer (ApiClient)           │
│  ├─ RequestUtility                      │
│  ├─ ResponseUtility                     │
│  └─ AssertionUtility                    │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│        Utility Layer                    │
│  ├─ ConfigUtility                       │
│  ├─ LogUtility                          │
│  ├─ DatabaseUtility                     │
│  ├─ FileUtility                         │
│  ├─ DateTimeUtility                     │
│  ├─ CalendarUtility                     │
│  └─ ReportUtility                       │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│      Infrastructure Layer               │
│  ├─ RestAssured                         │
│  ├─ HikariCP (Database Connection Pool) │
│  ├─ Log4j2 (Logging)                    │
│  └─ TestNG (Test Execution)             │
└─────────────────────────────────────────┘
```

---

## Features

### 1. **Core Utilities**

| Utility | Purpose |
|---------|---------|
| **ConfigUtility** | Load properties, manage environments, credentials |
| **RequestUtility** | Build and send HTTP requests (GET, POST, PUT, DELETE, PATCH) |
| **ResponseUtility** | Parse JSON/XML, extract values, validate responses |
| **LogUtility** | Centralized logging to console and file |
| **ReportUtility** | Generate ExtentReports and Allure Reports |
| **AssertionUtility** | Reusable assertions with fluent API |
| **FileUtility** | Handle JSON, Excel, CSV, text files |
| **DateTimeUtility** | Format, parse, and manipulate dates/times |
| **CalendarUtility** | Calendar operations (day, month, leap year, etc.) |
| **DatabaseUtility** | Execute SQL queries, compare results, connection pooling |

### 2. **API Client**

- **ApiClient** - Base class extending RequestUtility for common API operations
- Unified interface for all API methods
- Built-in response handling and assertion

### 3. **BDD Integration**

- **Feature Files** - Gherkin syntax for readable test scenarios
- **Step Definitions** - Implement Given/When/Then steps
- **Cucumber Runner** - Execute Cucumber scenarios with TestNG
- **Parallel Execution** - Run scenarios concurrently

### 4. **Reporting**

- **ExtentReports** - Beautiful HTML reports with screenshots
- **Allure Reports** - Interactive test results with history
- **Log Files** - Detailed execution logs with rolling file appender

### 5. **Database Integration**

- **HikariCP Connection Pooling** - Efficient database connections
- **Parameterized Queries** - Prevent SQL injection
- **Multi-Database Support** - MySQL, PostgreSQL, Oracle
- **Query Results** - Map database results for comparison

---

## Prerequisites

- **Java 11+** (either OpenJDK or Oracle JDK)
- **Maven 3.6+** (for project build)
- **Git** (for version control)
- **IDE** - IntelliJ IDEA or Eclipse
- **Database** (Optional) - MySQL/PostgreSQL/Oracle for DB tests

### Verify Installation

```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Verify Git
git --version
```

---

## Installation

### 1. Clone the Framework

```bash
git clone https://github.com/your-repo/api-automation-framework.git
cd api-automation-framework
```

### 2. Install Dependencies

```bash
# Clean and build the project
mvn clean install

# Or download dependencies only
mvn dependency:download-sources
```

### 3. Configure IDE

- **IntelliJ IDEA**:
  - File → Open → Select project root
  - Maven will auto-configure

- **Eclipse**:
  - File → Import → Existing Maven Projects
  - Select project root

### 4. Verify Installation

```bash
# Run a test to verify setup
mvn test -Denv=dev
```

---

## Project Structure

```
api-automation-framework/
│
├── src/
│   ├── main/
│   │   ├── java/com/apiframework/
│   │   │   ├── client/
│   │   │   │   └── ApiClient.java
│   │   │   └── utilities/
│   │   │       ├── AssertionUtility.java
│   │   │       ├── CalendarUtility.java
│   │   │       ├── ConfigUtility.java
│   │   │       ├── DatabaseUtility.java
│   │   │       ├── DateTimeUtility.java
│   │   │       ├── FileUtility.java
│   │   │       ├── LogUtility.java
│   │   │       ├── ReportUtility.java
│   │   │       ├── RequestUtility.java
│   │   │       └── ResponseUtility.java
│   │   └── resources/
│   │       ├── config_dev.properties
│   │       ├── config_qa.properties
│   │       ├── config_prod.properties
│   │       └── log4j2.xml
│   │
│   └── test/
│       ├── java/com/apiframework/
│       │   ├── runners/
│       │   │   └── ApiTestRunner.java
│       │   └── stepdefinitions/
│       │       └── DummyApiStepDefinitions.java
│       └── resources/
│           └── features/
│               └── DummyApiTest.feature
│
├── target/
│   ├── reports/
│   │   ├── cucumber-report.html
│   │   ├── extent-reports.html
│   │   └── allure-report/
│   └── logs/
│       └── api_framework.log
│
├── pom.xml
├── testng.xml
└── README.md
```

---

## Configuration

### 1. Environment Configuration

The framework supports multiple environments via **config_ENV.properties** files:

```bash
# Development
config_dev.properties

# QA
config_qa.properties

# Production
config_prod.properties
```

### 2. Setting Environment

```bash
# Run with development environment
mvn test -Denv=dev

# Run with QA environment
mvn test -Denv=qa

# Run with production environment
mvn test -Denv=prod
```

### 3. Sample Configuration (config_dev.properties)

```properties
# API Configuration
api.base.url=https://jsonplaceholder.typicode.com
api.timeout=30
api.retry.count=3

# Database Configuration
db.type=mysql
db.host=localhost
db.port=3306
db.name=api_test_db
db.user=root
db.password=root
db.driver=com.mysql.cj.jdbc.Driver

# Reporting
report.path=target/reports
report.extent.enabled=true
report.allure.enabled=true

# Logging
log.level=INFO
```

---

## Usage

### 1. Using ApiClient

```java
import com.apiframework.client.ApiClient;
import io.restassured.response.Response;

public class YourTest {
    public void testGetApi() {
        ApiClient apiClient = new ApiClient();
        
        // Execute GET request
        Response response = apiClient.executeGet("/posts/1");
        
        // Assert response
        apiClient.getAssertionUtil()
                .assertStatusCode(200)
                .assertJsonPathExists("userId")
                .assertResponseContains("title");
    }
}
```

### 2. Using Utilities Directly

```java
// Request building
RequestUtility request = new RequestUtility();
Response response = request.addHeader("Authorization", "Bearer token")
                           .addQueryParam("page", "1")
                           .get("/posts");

// Response handling
ResponseUtility responseUtil = new ResponseUtility(response);
String userId = responseUtil.getJsonPathString("userId");
Object postData = responseUtil.getJsonPath("data[0]");

// Assertions
AssertionUtility assertions = new AssertionUtility(response);
assertions.assertStatusCode(200)
          .assertJsonPathValue("id", 1)
          .assertResponseTimeIsLessThan(5000);

// Database operations
DatabaseUtility dbUtil = DatabaseUtility.getInstance();
List<Map<String, Object>> results = dbUtil.executeQuery(
    "SELECT * FROM posts WHERE id = ?", 1
);
Map<String, Object> row = dbUtil.executeSingleRowQuery(
    "SELECT userId, title FROM posts WHERE id = ?", 1
);

// File operations
FileUtility.writeJsonFile("output.json", data);
List<Map<String, String>> csvData = FileUtility.readCSVFile("input.csv");

// Date operations
LocalDate tomorrow = DateTimeUtility.addDaysToLocalDate(
    LocalDate.now(), 1
);
int dayOfWeek = CalendarUtility.getDayOfWeekNumber(LocalDate.now());
```

### 3. BDD Feature File Execution

Feature file: `src/test/resources/features/DummyApiTest.feature`

```gherkin
Feature: Test Dummy API

  Scenario: Validate GET API response
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response should contain "userId"
```

---

## Running Tests

### 1. Run All Tests

```bash
# Using Maven
mvn test

# Using Maven with specific environment
mvn test -Denv=dev

# Using TestNG directly
mvn test -Dtest=ApiTestRunner
```

### 2. Run Specific Cucumber Scenario

```bash
# Run only regression tests
mvn test -Dcucumber.filter.tags="@regression"

# Run only API tests
mvn test -Dcucumber.filter.tags="@api"

# Run specific feature file
mvn test -Dcucumber.filter.name="Validate GET API"
```

### 3. Run with Parallel Execution

```bash
# Run tests in parallel with 4 threads
mvn test -DthreadCount=4 -Dparallel=methods
```

### 4. Skip Tests

```bash
# Build without running tests
mvn clean install -DskipTests

# Skip integration tests
mvn test -DskipITs
```

---

## Reports

### 1. ExtentReports

**Location**: `target/reports/extent-reports.html`

Features:
- Beautiful HTML dashboard
- Test execution timeline
- Pass/Fail statistics
- Test logs and screenshots
- Custom metadata

### 2. Allure Reports

**Generate Allure Report**:

```bash
# Generate report from results
mvn allure:report

# Serve report on local server
mvn allure:serve
```

**Location**: Auto-opens in browser

### 3. Log Files

**Location**: `target/logs/api_framework.log`

Log4j2 Configuration Features:
- Console and file appenders
- Rolling file appenders (daily + size-based)
- Async logging for performance
- Different log levels per class

---

## Database Integration

### 1. Configure Database Connection

Edit `config_dev.properties`:

```properties
# MySQL Configuration
db.type=mysql
db.host=localhost
db.port=3306
db.name=test_db
db.user=root
db.password=root
db.driver=com.mysql.cj.jdbc.Driver
```

### 2. Sample DB Query

```java
import com.apiframework.utilities.DatabaseUtility;
import java.util.Map;

DatabaseUtility dbUtil = DatabaseUtility.getInstance();

// Execute SELECT query
List<Map<String, Object>> results = dbUtil.executeQuery(
    "SELECT * FROM users WHERE id = ?", userId
);

// Get single value
Object name = dbUtil.executeSingleValueQuery(
    "SELECT name FROM users WHERE id = ?", userId
);

// Get single row
Map<String, Object> user = dbUtil.executeSingleRowQuery(
    "SELECT * FROM users WHERE id = ?", userId
);

// UPDATE query
int rowsAffected = dbUtil.executeUpdate(
    "UPDATE users SET status = ? WHERE id = ?", "active", userId
);

// INSERT query
int newId = dbUtil.executeInsert(
    "INSERT INTO users (name, email) VALUES (?, ?)", 
    "John Doe", "john@example.com"
);

// DELETE query
int deletedRows = dbUtil.executeDelete(
    "DELETE FROM users WHERE id = ?", userId
);

// Close connection pool
dbUtil.closeConnectionPool();
```

### 3. Supported Databases

| Database | Driver | Example |
|----------|--------|---------|
| MySQL | com.mysql.cj.jdbc.Driver | jdbc:mysql://localhost:3306/db |
| PostgreSQL | org.postgresql.Driver | jdbc:postgresql://localhost:5432/db |
| Oracle | oracle.jdbc.OracleDriver | jdbc:oracle:thin:@localhost:1521:db |

---

## BDD with Cucumber

### 1. Create Feature File

**File**: `src/test/resources/features/YourTest.feature`

```gherkin
Feature: User API Tests

  Background:
    Given the API is ready

  Scenario: Create a new user
    When I send a POST request to "/users" with body:
      """
      {
        "name": "John Doe",
        "email": "john@example.com"
      }
      """
    Then the response status code should be 201
    And the response should contain "id"

  Scenario Outline: Get user by ID
    Given the user id is "<userId>"
    When I send a GET request to "/users/<userId>"
    Then the response status code should be 200
    
    Examples:
      | userId |
      | 1      |
      | 2      |
      | 3      |
```

### 2. Implement Step Definitions

**File**: `src/test/java/com/apiframework/stepdefinitions/YourStepDefinitions.java`

```java
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class YourStepDefinitions {
    private ApiClient apiClient;
    private Response response;
    
    @Given("the API is ready")
    public void apiIsReady() {
        apiClient = new ApiClient();
    }
    
    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) {
        response = apiClient.executeGet(endpoint);
    }
    
    @Then("the response status code should be {int}")
    public void validateStatusCode(int expectedStatus) {
        apiClient.getAssertionUtil().assertStatusCode(expectedStatus);
    }
}
```

### 3. Run Cucumber Tests

```bash
# Run all scenarios
mvn test

# Run with specific tags
mvn test -Dcucumber.filter.tags="@api and @regression"

# Run with parallel execution
mvn test -DthreadCount=4 -Dparallel=methods
```

---

## Utilities Reference

### ConfigUtility

Load properties from environment-specific config files.

```java
ConfigUtility config = ConfigUtility.getInstance();
String baseUrl = config.getBaseURL();
int timeout = config.getTimeout();
String dbHost = config.getDBHost();
```

### RequestUtility

Build and send HTTP requests with fluent API.

```java
RequestUtility request = new RequestUtility();
Response response = request.addHeader("Auth", "token")
                           .addQueryParam("page", "1")
                           .setBody(requestPayload)
                           .post("/endpoint");
```

### ResponseUtility

Parse and validate API responses.

```java
ResponseUtility response = new ResponseUtility(apiResponse);
String userId = response.getJsonPathString("userId");
boolean statusOk = response.isResponseSuccessful();
long responseTime = response.getResponseTime();
```

### AssertionUtility

Make fluent assertions on responses.

```java
AssertionUtility assertion = new AssertionUtility(response);
assertion.assertStatusCode(200)
         .assertJsonPathValue("id", 1)
         .assertResponseTimeIsLessThan(5000);
```

### DatabaseUtility

Execute SQL queries and manage connections.

```java
DatabaseUtility dbUtil = DatabaseUtility.getInstance();
List<Map<String, Object>> results = dbUtil.executeQuery(
    "SELECT * FROM table WHERE id = ?", id
);
```

### FileUtility

Handle file read/write operations.

```java
// JSON
FileUtility.writeJsonFile("file.json", data);
MyClass obj = FileUtility.readJsonFile("file.json", MyClass.class);

// CSV
List<Map<String, String>> rows = FileUtility.readCSVFile("file.csv");

// Excel
List<Map<String, Object>> data = FileUtility.readExcelFile(
    "file.xlsx", "Sheet1"
);
```

### DateTimeUtility

Handle date and time operations.

```java
LocalDate today = DateTimeUtility.getCurrentLocalDate();
String formatted = DateTimeUtility.formatLocalDate(
    today, "yyyy-MM-dd"
);
LocalDate tomorrow = DateTimeUtility.addDaysToLocalDate(today, 1);
```

### CalendarUtility

Calendar operations.

```java
String dayName = CalendarUtility.getDayOfWeek(LocalDate.now());
boolean isLeapYear = CalendarUtility.isLeapYear(2024);
int daysInMonth = CalendarUtility.getDaysInMonth(2024, 12);
```

### LogUtility

Centralized logging.

```java
LogUtility.info("Information message");
LogUtility.error("Error message", exception);
LogUtility.logAPIRequest("GET", "/endpoint", payload);
```

### ReportUtility

Generate professional reports.

```java
ReportUtility.initializeExtentReports();
ReportUtility.startTest("Test Name", "Description");
ReportUtility.logPass("Step passed");
ReportUtility.logFail("Step failed");
ReportUtility.flushExtentReports();
```

---

## CI/CD Integration

### 1. Jenkins Pipeline

```groovy
pipeline {
    agent any
    
    environment {
        JAVA_HOME = '/usr/lib/jvm/java-11'
        MAVEN_HOME = '/usr/share/maven'
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/repo.git'
            }
        }
        
        stage('Build') {
            steps {
                sh 'mvn clean install -DskipTests'
            }
        }
        
        stage('Test') {
            steps {
                sh 'mvn test -Denv=qa'
            }
        }
        
        stage('Report') {
            steps {
                publishHTML([
                    reportDir: 'target/reports',
                    reportFiles: 'extent-reports.html',
                    reportName: 'Extent Report'
                ])
            }
        }
    }
    
    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}
```

### 2. GitHub Actions

```yaml
name: API Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v2
    
    - name: Set up Java
      uses: actions/setup-java@v2
      with:
        java-version: '11'
    
    - name: Run tests
      run: mvn test -Denv=dev
    
    - name: Upload reports
      uses: actions/upload-artifact@v2
      with:
        name: test-reports
        path: target/reports/
```

---

## Best Practices

### 1. Test Design

- ✅ **Single Responsibility**: Each test validates one behavior
- ✅ **Clear Names**: Use descriptive test names
- ✅ **Data Driven**: Use parameterized tests with multiple data sets
- ✅ **Independent**: Tests should not depend on each other
- ✅ **DRY**: Don't repeat test code - use utilities
- ✅ **Stable**: Avoid flaky tests with proper waits

### 2. Test Data Management

```java
// Use data files for test data
List<Map<String, String>> testData = FileUtility.readCSVFile(
    "src/test/resources/testdata/users.csv"
);

// Use database for production-like scenarios
Map<String, Object> userData = DatabaseUtility.getInstance()
    .executeSingleRowQuery("SELECT * FROM users WHERE id = ?", userId);
```

### 3. Assertion Patterns

```java
// Use fluent API for readability
apiClient.getAssertionUtil()
    .assertStatusCode(200)
    .assertJsonPathExists("userId")
    .assertResponseTimeIsLessThan(5000);

// Use specific assertions over generic ones
// Good:
assertions.assertJsonPathValue("status", "active");
// Avoid:
assertions.assertTrue(response.contains("status") && response.contains("active"));
```

### 4. Error Handling

```java
// Log errors properly
try {
    response = apiClient.executeGet("/endpoint");
} catch (Exception e) {
    LogUtility.error("API call failed: " + e.getMessage(), e);
    ReportUtility.logFail("Test failed: " + e.getMessage());
    throw e;
}
```

### 5. Parameterized Queries

```java
// Always use parameterized queries to prevent SQL injection
// Good:
String query = "SELECT * FROM users WHERE id = ? AND status = ?";
results = DatabaseUtility.getInstance().executeQuery(query, userId, "active");

// Avoid:
String query = "SELECT * FROM users WHERE id = " + userId + " AND status = 'active'";
```

---

## Troubleshooting

### Issue: Maven Build Fails

**Solution**:
```bash
# Clear Maven cache
mvn clean
rmdir /s %USERPROFILE%\.m2\repository  # Windows
rm -rf ~/.m2/repository  # Linux/Mac

# Reinstall dependencies
mvn install
```

### Issue: Database Connection Fails

**Solution**:
1. Verify database credentials in `config_env.properties`
2. Check database server is running
3. Verify database driver is in classpath (pom.xml)
4. Test connection: `DatabaseUtility.getInstance().testConnection()`

### Issue: Reports Not Generated

**Solution**:
```bash
# Ensure reports directory exists
mvn clean install -DskipTests

# Check report path in config
report.path=target/reports

# Verify ExtentReports is enabled
report.extent.enabled=true
```

### Issue: Tests Running Slowly

**Solution**:
```properties
# Increase timeout in config
api.timeout=60

# Reduce parallel threads if system is overloaded
# Or increase threads if system has capacity
```

### Issue: Log Files Not Created

**Solution**:
1. Check log4j2.xml configuration
2. Verify log directory: `target/logs/`
3. Check file permissions
4. Ensure log.dir path exists

---

## Support & Contact

For issues, questions, or contributions:

- **Email**: support@apiframework.com
- **GitHub Issues**: [Link to issues]
- **Documentation**: [Link to docs]
- **Slack**: [Link to slack channel]

---

## License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## Contributing

Contributions are welcome! Please:

1. Fork the repository
2. Create a feature branch
3. Add tests for new functionality
4. Submit a pull request

---

**Happy Testing! 🚀**


