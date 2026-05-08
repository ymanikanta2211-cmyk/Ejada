# Ejada Automation Framework

A production-grade test automation project built for the **Ejada Senior Automation Tester** assignment.

---

## Technology Stack

| Layer | Technology |
|---|---|
| Language | Java 11 |
| UI Automation | Selenium WebDriver 4 |
| BDD Framework | Cucumber 7 (Gherkin) |
| Test Runner | TestNG 7 |
| Driver Management | WebDriverManager (auto binary download) |
| API Testing | REST Assured 5 |
| Reporting | Allure Reports 2 |
| Build Tool | Maven |

---

## Project Structure

```
ejada-automation-framework/
├── pom.xml                              # Maven dependencies & build config
├── testng.xml                           # Test suite: parallel Chrome + Firefox + API
├── README.md
└── src/
    ├── main/java/com/ejada/
    │   ├── config/
    │   │   └── ConfigManager.java       # Singleton config loader
    │   ├── pages/                       # Page Object Model
    │   │   ├── BasePage.java
    │   │   ├── LoginPage.java
    │   │   ├── InventoryPage.java
    │   │   ├── CartPage.java
    │   │   ├── CheckoutPage.java
    │   │   └── OrderConfirmationPage.java
    │   └── utils/
    │       ├── DriverFactory.java       # ThreadLocal WebDriver (parallel-safe)
    │       ├── WaitUtils.java           # Explicit wait helpers
    │       └── ScreenshotUtils.java     # Failure screenshots + Allure attach
    └── test/
        ├── java/com/ejada/
        │   ├── hooks/
        │   │   └── Hooks.java           # @Before / @After Cucumber hooks
        │   ├── stepdefs/
        │   │   ├── LoginSteps.java
        │   │   └── OrderSteps.java
        │   ├── runners/
        │   │   ├── ChromeRunner.java    # TestNG runner — Chrome
        │   │   └── FirefoxRunner.java   # TestNG runner — Firefox
        │   └── api/
        │       └── SimpleBooksApiTest.java  # REST Assured API tests
        └── resources/
            ├── config/
            │   └── config.properties    # External configuration
            └── features/
                ├── login.feature        # 9 login scenarios
                └── order.feature        # Full order flow
```

---

## Prerequisites

- Java 11+
- Maven 3.8+
- Chrome and/or Firefox installed
- Internet access (WebDriverManager auto-downloads driver binaries)

---

## Running Tests

### Run entire suite (Chrome + Firefox + API in parallel)
```bash
mvn clean test
```

### Run on a specific browser
```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=chrome
```

### Run in headless mode
```bash
mvn clean test -Dheadless=true
```

### Run only smoke tests
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

### Run only API tests
```bash
mvn clean test -Dcucumber.filter.tags="@api"
```

---

## Generating the Allure Report

```bash
# Generate and open report after a test run
mvn allure:serve

# Or generate static HTML report
mvn allure:report
# Open: target/site/allure-maven-plugin/index.html
```

---

## Configuration

Edit `src/test/resources/config/config.properties`:

```properties
browser=chrome           # chrome | firefox
headless=false           # true for CI/CD pipelines
ui.base.url=https://www.saucedemo.com/
api.base.url=https://simple-books-api.click
implicit.wait=10
explicit.wait=15
screenshot.on.failure=true
```

All properties can be overridden via `-D` system properties on the CLI.

---

## Test Coverage

### UI — Login Scenarios (login.feature)
| Scenario | Tag |
|---|---|
| Valid login — standard_user | @smoke @valid_login |
| Valid login — performance_glitch_user | @valid_login |
| Valid login — problem_user | @valid_login |
| Invalid username | @invalid_login |
| Wrong password | @invalid_login |
| Empty username | @invalid_login |
| Empty password | @invalid_login |
| Both fields empty | @invalid_login |
| Locked-out user | @locked_out |

### UI — Order Flow (order.feature)
| Scenario | Tag |
|---|---|
| Full order: add to cart → checkout → confirm | @smoke @full_order |

### API — Simple Books API (SimpleBooksApiTest.java)
| Test | Method |
|---|---|
| API status check | GET /status |
| List all books | GET /books |
| Filter fiction books | GET /books?type=fiction |
| Get single book | GET /books/{id} |
| Full order workflow | Register client → Submit order → Get orders → Update order → Delete order |
| Order without auth (401) | POST /orders |
| Non-existent book (404) | GET /books/9999 |

---

## Design Decisions

- **ThreadLocal WebDriver** — guarantees each parallel thread has its own isolated browser instance, preventing race conditions.
- **ConfigManager singleton** — single source of truth for all configuration; system properties override file values for CI flexibility.
- **Page Object Model** — all element locators and interactions are encapsulated in page classes; step definitions contain zero raw Selenium calls.
- **WebDriverManager** — eliminates manual driver binary management; drivers are auto-downloaded and cached.
- **Allure + screenshot on failure** — every failed scenario automatically captures a screenshot and attaches it to the report.

---

## Parallel Execution Configuration

The framework is optimized for efficient parallel execution with controlled resource usage:

| Component | Setting | Details |
|---|---|---|
| Suite Level | `parallel="tests"` | Chrome and Firefox tests run in parallel |
| Suite Thread Count | `thread-count="2"` | Maximum 2 concurrent test suites |
| Chrome Test | `thread-count="2"` | 2 parallel Chrome browser instances |
| Firefox Test | `thread-count="2"` | 2 parallel Firefox browser instances |
| **Total Max Browsers** | **4** | 2 Chrome + 2 Firefox running simultaneously |

This configuration provides:
- ✅ Fast execution with parallelism
- ✅ Controlled resource usage (limited to 4 browsers max)
- ✅ ThreadLocal isolation prevents browser cross-contamination
- ✅ Each browser instance runs independently with its own driver

To adjust thread counts, edit `testng.xml` and modify the `thread-count` attribute in the `<test>` tags.

---

## Author

Built for the Ejada Senior Automation Tester Assignment.
