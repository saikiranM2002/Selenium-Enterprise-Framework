# Selenium Enterprise Test Automation Framework

![CI Pipeline](https://github.com/saikiranM2002/Selenium-Enterprise-Framework/actions/workflows/ci.yml/badge.svg)

A production-grade, thread-safe UI test automation framework built with **Java 25**, **Selenium 4**, **TestNG**, and **Maven**, targeting the [SauceDemo](https://www.saucedemo.com/) e-commerce application.

---

## Tech Stack & Tooling
* **Language:** Java 25 (LTS)
* **Automation Engine:** Selenium WebDriver 4 (with Selenium Manager)
* **Test Runner:** TestNG (Parallel execution & Data-Driven Testing)
* **Build Tool:** Apache Maven (Surefire Plugin for CLI execution)
* **Reporting:** ExtentReports 5 (Spark HTML Reporter with failure screenshots)
* **Logging:** Log4j2 (Console + Rolling File Appender)
* **CI/CD:** GitHub Actions (Automated headless Chrome execution on `ubuntu-latest`)

---

## Key Architectural Highlights
* **Page Object Model (POM):** Strict separation of page locators/actions (`src/main/java`) and test assertions (`src/test/java`) with a shared `BasePage` parent class.
* **Thread-Safe Parallel Execution:** Uses `ThreadLocal<WebDriver>` in `BaseTest` and `ThreadLocal<ExtentTest>` in `TestListener` to run multiple tests concurrently without session collisions or memory leaks.
* **Centralized Explicit Waits:** All UI interactions are routed through `ElementUtils` using `WebDriverWait` and `ExpectedConditions` (zero `Thread.sleep()` or conflicting implicit waits).
* **Externalized Configuration & CLI Overrides:** Reads defaults from `config.properties` via `ConfigReader`, with runtime overrides for browser and headless mode via Maven CLI flags (`-Dbrowser`, `-Dheadless`).
* **Automated Failure Diagnostics:** Custom TestNG `ITestListener` automatically captures timestamped screenshots on test failure and attaches them via portable relative paths to the ExtentReport.
* **Structured Rolling Logs:** Log4j2 writes thread-tagged, timestamped execution logs to both the console and `logs/automation.log` with automated size/time rollover.

---

## Project Structure
```text
Selenium-Enterprise-Framework
├── .github/workflows/
│   └── ci.yml                  # GitHub Actions CI/CD pipeline
├── src/
│   ├── main/
│   │   ├── java/com/swaglabs/
│   │   │   ├── config/         # ConfigReader.java
│   │   │   ├── pages/          # BasePage, LoginPage, InventoryPage, CartPage, CheckoutPage
│   │   │   └── utils/          # ElementUtils, ScreenshotUtils, ExtentManager
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.xml
│   └── test/
│       └── java/com/swaglabs/
│           ├── base/           # BaseTest.java (ThreadLocal WebDriver & CLI options)
│           ├── listeners/      # TestListener.java (ITestListener + ExtentReports)
│           └── tests/          # LoginTest.java (@DataProvider), CheckoutTest.java (E2E)
├── pom.xml
└── testng.xml                  # Parallel suite configuration