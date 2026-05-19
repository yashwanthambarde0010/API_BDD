# Quick Start Guide

Get up and running with the API Automation Framework in 5 minutes!

## Prerequisites

- Java 11+
- Maven 3.6+
- Git

## Quick Setup

### 1. Clone Repository
```bash
git clone https://github.com/your-org/api-automation-framework.git
cd api-automation-framework
```

### 2. Build Project
```bash
mvn clean install
```

### 3. Run Tests
```bash
mvn test -Denv=dev
```

### 4. View Reports
```bash
# Open in browser (Windows)
start target/reports/extent-reports.html

# macOS
open target/reports/extent-reports.html

# Linux
xdg-open target/reports/extent-reports.html
```

---

## Common Commands

```bash
# Run all tests
mvn test -Denv=dev

# Run specific tag
mvn test -Dcucumber.filter.tags="@api"

# Run with parallel execution
mvn test -DthreadCount=4 -Dparallel=methods

# View help
mvn help
```

---

## Project Structure

```
api-automation-framework/
├── src/main/java/com/apiframework/
│   ├── client/ApiClient.java              # Base API client
│   └── utilities/                         # All utility classes
├── src/test/java/com/apiframework/
│   ├── stepdefinitions/                   # Cucumber steps
│   ├── runners/ApiTestRunner.java         # Test runner
│   └── hooks/Hooks.java                   # Test hooks
├── src/test/resources/
│   ├── features/DummyApiTest.feature      # Feature file
│   └── testdata/                          # Test data files
├── src/main/resources/
│   ├── config_dev.properties              # Dev config
│   └── log4j2.xml                         # Logging
├── pom.xml                                # Maven config
└── docker-compose.yml                     # Database setup
```

---

## Next Steps

1. Review [SETUP_GUIDE.md](SETUP_GUIDE.md) for detailed setup
2. Read [README.md](README.md) for comprehensive documentation
3. Modify feature files in `src/test/resources/features/`
4. Create step definitions in `src/test/java/com/apiframework/stepdefinitions/`
5. Configure database in `config_dev.properties`

---

## Troubleshooting

**Maven not found?**
```bash
# Add Maven to PATH and restart terminal
```

**Tests fail with timeout?**
```bash
# Increase timeout in config_dev.properties
api.timeout=60
```

**Database connection error?**
```bash
# Verify database is running
# Update credentials in config_dev.properties
```

---

For more help, see [SETUP_GUIDE.md](SETUP_GUIDE.md) or open an issue on GitHub.

Happy Testing! 🚀

