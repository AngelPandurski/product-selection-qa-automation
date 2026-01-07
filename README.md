# QA Automation - Product Selection Platform

This is a comprehensive QA Automation project for testing the Product Selection Platform using Selenium WebDriver and TestNG.

## 📋 Table of Contents

- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Technologies Used](#technologies-used)
- [Setup Instructions](#setup-instructions)
- [Running Tests](#running-tests)
- [Test Cases](#test-cases)
- [Configuration](#configuration)
- [Best Practices](#best-practices)

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser installed
- Product Selection Platform running on `http://localhost:8081`

## Project Structure

```
qa-automation/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── demo/
│       │               ├── pages/          # Page Object Model classes
│       │               ├── tests/          # Test classes
│       │               └── utils/           # Utility classes
│       └── resources/
│           ├── config.properties          # Configuration file
│           └── testng.xml                  # TestNG suite configuration
├── pom.xml                                # Maven dependencies
└── README.md
```

## Technologies Used

- **Selenium WebDriver 4.15.0** - Browser automation
- **TestNG 7.8.0** - Test framework
- **WebDriverManager 5.6.2** - Automatic driver management
- **Maven** - Build and dependency management

## Setup Instructions

1. **Clone or navigate to the project:**
   ```bash
   cd qa-automation
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Configure the application:**
   - Ensure the Product Selection Platform is running on `http://localhost:8081`
   - Update `src/test/resources/config.properties` if needed

4. **Run tests:**
   ```bash
   mvn test
   ```

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test class:
```bash
mvn test -Dtest=HomePageTest
```

### Run tests from TestNG XML:
```bash
mvn test
```

### Run tests with specific browser:
Edit `config.properties` and set:
```properties
browser=chrome  # or firefox, edge
headless=false
```

## Test Cases

### 1. HomePageTest
- ✅ Verify home page loads successfully
- ✅ Verify hero section content
- ✅ Verify navigation to register page
- ✅ Verify navigation to login page

### 2. RegistrationTest
- ✅ Verify registration page loads
- ✅ Test successful user registration
- ✅ Test registration with missing fields
- ✅ Test navigation to login from register page

### 3. LoginTest
- ✅ Verify login page loads
- ✅ Test login with invalid credentials
- ✅ Test navigation to register from login page

### 4. ProductSelectionTest
- ✅ Verify products page loads after login
- ✅ Test category selection
- ✅ Test product selection

### 5. AdminTest
- ✅ Verify admin page is accessible
- ✅ Test add product functionality
- ✅ Test navigation to notifications

## Configuration

Edit `src/test/resources/config.properties`:

```properties
base.url=http://localhost:8081
browser=chrome
headless=false
implicit.wait=10
explicit.wait=20

admin.email=admin@test.com
admin.password=admin123
```

### Configuration Options:

- **base.url**: Base URL of the application
- **browser**: Browser to use (chrome, firefox, edge)
- **headless**: Run browser in headless mode (true/false)
- **implicit.wait**: Implicit wait time in seconds
- **explicit.wait**: Explicit wait time in seconds

## Best Practices

### Page Object Model (POM)
- All page interactions are encapsulated in Page classes
- Reduces code duplication and improves maintainability
- Makes tests more readable

### Base Classes
- `BaseTest`: Handles WebDriver setup and teardown
- `BasePage`: Common page methods and utilities

### Test Data
- Use unique test data (timestamps) to avoid conflicts
- Store configuration in properties file

### Wait Strategies
- Implicit waits for general element loading
- Explicit waits for specific conditions
- Avoid hard-coded Thread.sleep() where possible

## Troubleshooting

### Tests fail with "Element not found"
- Ensure the application is running on the correct port
- Check if elements have changed in the UI
- Increase wait times in `config.properties`

### Browser driver issues
- WebDriverManager automatically downloads drivers
- Ensure browser is installed and up to date

### Port conflicts
- Ensure port 8081 is available
- Update `base.url` in `config.properties` if using different port

## Future Enhancements

- [ ] Add API testing with RestAssured
- [ ] Implement data-driven testing with TestNG DataProvider
- [ ] Add screenshot on test failure
- [ ] Integrate with CI/CD (Jenkins, GitHub Actions)
- [ ] Add Allure reports for better test reporting
- [ ] Add cross-browser testing matrix
- [ ] Add mobile testing with Appium

## Contact

For questions or issues, please contact the development team.

