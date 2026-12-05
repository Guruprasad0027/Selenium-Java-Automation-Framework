# Selenium Java Automation Framework

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.25-green)
![TestNG](https://img.shields.io/badge/TestNG-7.10-red)
![Maven](https://img.shields.io/badge/Build-Maven-blue)

An end-to-end UI test automation framework for the public demo shop
[Sauce Demo](https://www.saucedemo.com/), built with **Selenium WebDriver, Java, TestNG and Maven**
using the **Page Object Model** design pattern. Every run produces an interactive **HTML dashboard**
with pass/fail charts and failure screenshots.

## Features

- Page Object Model (clean, reusable page classes)
- Cross-browser: Chrome, Firefox, Edge (headless supported)
- Parallel test execution (thread-safe `ThreadLocal<WebDriver>`)
- Automatic driver management (WebDriverManager - no manual driver downloads)
- **ExtentReports dashboard** with automatic screenshots on failure
- Log4j2 logging to console and `logs/automation.log`
- Configurable through `config.properties` or command-line `-D` flags
- GitHub Actions CI pipeline that uploads the dashboard as an artifact

## Project structure

```
selenium-java-automation-framework
├── pom.xml
├── testng.xml
├── .github/workflows/ci.yml
└── src
    ├── main/java/com/automation
    │   ├── pages/        BasePage, LoginPage, InventoryPage, CartPage, CheckoutPage
    │   └── utils/        ConfigReader, DriverFactory, ScreenshotUtil
    └── test
        ├── java/com/automation
        │   ├── base/       BaseTest
        │   ├── listeners/  TestListener, ExtentManager
        │   └── tests/      LoginTests, InventoryTests, CheckoutTests
        └── resources/      config.properties, log4j2.xml
```

## Test coverage (16 tests)

| Area | Scenarios |
|------|-----------|
| Login | valid login, wrong password, locked-out user, empty username, empty password, logout |
| Inventory | 6 products shown, sort price low-high, sort name Z-A, add 1 / add 3 / remove item (cart badge) |
| Checkout | item appears in cart, full purchase, missing first name, missing postal code |

## Prerequisites

- JDK 17 or newer
- Maven 3.8+
- Google Chrome (or Firefox / Edge)
- Internet access (tests run against saucedemo.com)

## Run the tests

```bash
# default: Chrome, visible browser
mvn clean test

# headless Chrome
mvn clean test -Dheadless=true

# other browsers
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

## View the dashboard

After the run, open:

```
target/extent-report/ExtentReport.html
```

It shows the pass/fail summary, per-test status, categories, timeline, system info,
and a screenshot for every failed test.

## Configuration

`src/test/resources/config.properties`

| Key | Default | Description |
|-----|---------|-------------|
| base.url | https://www.saucedemo.com/ | Application under test |
| browser | chrome | chrome / firefox / edge |
| headless | false | Run without a visible browser |
| timeout.seconds | 10 | Explicit wait timeout |

Any key can be overridden: `mvn test -Dtimeout.seconds=20`.

## Continuous Integration

`.github/workflows/ci.yml` runs the suite in headless Chrome on every push / pull request.
Download the **extent-report** artifact from the Actions run to see the dashboard.

## Push to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Selenium Java automation framework"
git branch -M main
git remote add origin https://github.com/<your-username>/selenium-java-automation-framework.git
git push -u origin main
```

## Tech stack

Java 17 · Selenium 4 · TestNG · Maven · WebDriverManager · ExtentReports · Log4j2 · GitHub Actions

## License

MIT
