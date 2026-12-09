# OpenCart Selenium TestNG Automation Framework

A scalable, hybrid UI test automation framework for **OpenCart** built with **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**. Designed with Page Object Model (POM), Excel-based data-driven testing, structured logging, rich HTML reporting with failure screenshots, and containerized cross-browser execution via Docker Selenium Grid.

---

## Tech Stack & Tools

* **Language:** Java
* **Automation:** Selenium WebDriver 4
* **Test Runner:** TestNG (Grouping, Parameterization, DataProviders)
* **Build & Dependency Management:** Maven
* **Design Pattern:** Page Object Model (POM) with PageFactory
* **Data-Driven Testing:** Apache POI (Excel)
* **Logging:** Log4j2 (per-test-case log routing via `ThreadContext`)
* **Reporting:** ExtentReports (Spark HTML Reporter with auto-attached failure screenshots)
* **Containerization:** Docker & Docker Compose (Selenium Grid Hub + Chrome & Firefox nodes)

---

## Project Structure

```text
opencart-selenium-testng-framework/
├── src/
│   ├── test/
│   │   ├── java/
│   │   │   ├── pageObjects/       # Page classes (HomePage, LoginPage, MyAccountPage, etc.)
│   │   │   ├── testBase/          # BaseClass (WebDriver setup, teardown, screenshots, utilities)
│   │   │   ├── testCases/         # TestNG test classes (Registration, Login, Data-Driven)
│   │   │   └── utilities/         # ConfigReader, DataProviders, ExcelUtility, ExtentReportManager
│   │   └── resources/             # config.properties, log4j2.xml
├── testData/                      # Excel test data files
├── reports/                       # Generated timestamped ExtentReports (HTML)
├── screenshots/                   # Captured screenshots on test failure
├── logs/                          # Log4j2 execution logs
├── docker-compose.yml             # Selenium Grid Hub & browser nodes setup
├── testng.xml                     # Suite, group, and cross-browser execution config
└── pom.xml                        # Maven dependencies and plugins

```

---

## Key Features

* **Cross-Browser Execution:** Run tests on Chrome, Edge, or Firefox via `testng.xml` parameters.
* **Group-Based Runs:** Execute `Sanity`, `Regression`, `Master`, or `Datadriven` suites selectively.
* **Data-Driven Testing:** Externalized login and test datasets managed through Excel and TestNG `@DataProvider`.
* **Automated Failure Diagnostics:** Captures and embeds screenshots directly into timestamped ExtentReports on test failure.
* **Dockerized Selenium Grid:** Spin up isolated Chrome and Firefox nodes locally using Docker Compose.

---

## Prerequisites

* Java JDK 11 or higher
* Maven 3.8+
* Docker Desktop (optional, for Selenium Grid execution)

---

## How to Run Tests

### 1. Clone the Repository

```bash
git clone [https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework.git](https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework.git)
cd opencart-selenium-testng-framework

```

### 2. Run Locally via Maven

```bash
mvn clean test

```

*(Or right-click `testng.xml` in IntelliJ IDEA / Eclipse and select **Run**.)*

### 3. Run on Docker Selenium Grid

Start the Selenium Hub and browser nodes:

```bash
docker compose up -d

```

Verify the Grid console at `http://localhost:4444`, execute your grid suite, and tear down containers when finished:

```bash
docker compose down

```

---

## Reports & Logs

* **Extent Reports:** Saved under `/reports/` with timestamps and automatically opened in the default browser after execution.
* **Failure Screenshots:** Saved under `/screenshots/` and linked inside the HTML report.
* **Execution Logs:** Saved under `/logs/` using Log4j2.

---

## Author

**Kalyan Kumar Gogulamudi**
