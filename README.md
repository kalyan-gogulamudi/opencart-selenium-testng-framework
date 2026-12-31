<div align="center">

# 🌐 OpenCart Selenium TestNG Automation Framework

**A scalable, hybrid UI test automation framework for OpenCart built with Java, Selenium WebDriver 4, TestNG, and Maven—featuring Page Object Model, Excel data-driven testing, thread-safe logging, ExtentReports with failure screenshots, and Docker Selenium Grid execution.**

[![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Selenium](https://img.shields.io/badge/Selenium%20WebDriver-4-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-Framework-FF4500?style=for-the-badge)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Apache%20Maven-3.8%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Docker](https://img.shields.io/badge/Docker-Selenium%20Grid-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)
[![ExtentReports](https://img.shields.io/badge/Reporting-ExtentReports-2B579A?style=for-the-badge)](https://www.extentreports.com/)

[Repository](https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework) • [Architecture](#-architecture) • [Project Structure](#-project-structure) • [Setup & Execution](#-getting-started) • [Docker Grid](#-running-on-docker-selenium-grid) • [Reports & Logs](#-reports--logs) • [Author](#-author)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
- [Key Features](#-key-features)
- [Technology Stack & Tools](#-technology-stack--tools)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Running Tests](#-running-tests)
- [Running on Docker Selenium Grid](#-running-on-docker-selenium-grid)
- [Reports & Logs](#-reports--logs)
- [Extending the Framework](#-extending-the-framework)
- [Troubleshooting](#-troubleshooting)
- [Author](#-author)

---

## 📖 Overview

This repository implements an end-to-end **Hybrid UI Test Automation Framework** for the **OpenCart** e-commerce application using **Java**, **Selenium WebDriver 4**, **TestNG**, and **Maven**.

Designed for maintainability, parallel readiness, and clean separation of concerns, the framework combines **Page Object Model (POM)** with `PageFactory`, externalized **Excel data-driven testing** via Apache POI, per-test **Log4j2** diagnostic logging, interactive **ExtentReports** HTML dashboards with automatic failure screenshot capture, and containerized cross-browser execution on **Docker Selenium Grid**.

---

## 🏗 Architecture

```mermaid
flowchart LR
    A[testng.xml / Maven CLI] --> B[Test Cases\ntestCases.*]
    C[Excel Datasets\ntestData/*.xlsx] --> D[DataProviders & ExcelUtility]
    D --> B
    E[config.properties] --> F[BaseClass & ConfigReader]
    F --> B
    B --> G[Page Objects\npageObjects.* + PageFactory]
    G --> H{Execution Target}
    H -->|Local| I[Chrome / Edge / Firefox]
    H -->|Containerized| J[Docker Selenium Grid\nHub + Chrome & Firefox Nodes]
    I --> K[ExtentReports HTML,\nFailure Screenshots & Log4j2]
    J --> K
```

---

## ✨ Key Features

- **Page Object Model (POM) with PageFactory:** Cleanly separates web element locators and page interactions (`pageObjects`) from test assertions (`testCases`).
- **Cross-Browser Execution:** Parameterized browser selection supporting **Chrome**, **Edge**, and **Firefox** via `testng.xml`.
- **Group-Based Suite Execution:** Run targeted test subsets selectively using TestNG groups (`Sanity`, `Regression`, `Master`, and `Datadriven`).
- **Excel Data-Driven Testing:** Externalizes login and functional test datasets in `.xlsx` workbooks powered by **Apache POI** and TestNG `@DataProvider`.
- **Automated Failure Diagnostics:** Automatically captures screenshots on test failure, stores them under `/screenshots/`, and embeds them directly inside timestamped **ExtentReports**.
- **Thread-Safe Per-Test Logging:** Uses **Log4j2** with `ThreadContext` routing to isolate execution logs cleanly per test case.
- **Dockerized Selenium Grid:** Spins up an isolated Selenium Grid Hub alongside Chrome and Firefox browser nodes using **Docker Compose**.

---

## 🛠 Technology Stack & Tools

| Category | Tool / Library | Details |
| :--- | :--- | :--- |
| **Language** | Java (`JDK 11+`) | Core object-oriented programming language |
| **UI Automation** | Selenium WebDriver `4` | Browser automation and cross-browser W3C WebDriver protocol |
| **Test Runner** | TestNG | Test lifecycle, grouping, XML parameterization, listeners, and `@DataProvider` |
| **Build Tool** | Apache Maven (`3.8+`) | Dependency resolution, build lifecycle, and Surefire test execution |
| **Design Pattern** | POM + `PageFactory` | Maintainable, reusable page classes and element initialization |
| **Data-Driven Engine** | Apache POI | Reading external `.xlsx` Excel test data files |
| **Logging** | Log4j2 | Structured execution logging with per-test routing via `ThreadContext` |
| **Reporting** | ExtentReports | Spark HTML reports with timestamps and auto-attached failure screenshots |
| **Containerization** | Docker & Docker Compose | Containerized Selenium Grid Hub with Chrome & Firefox nodes |

---

## 📂 Project Structure

```text
opencart-selenium-testng-framework/
├── pom.xml                                  # Maven dependencies and build plugins
├── testng.xml                               # Suite, group, listener, and cross-browser config
├── docker-compose.yml                       # Selenium Grid Hub & Chrome/Firefox nodes setup
├── testData/                                # External Excel (.xlsx) test datasets
├── src/
│   └── test/
│       ├── java/
│       │   ├── pageObjects/                 # Page classes (HomePage, LoginPage, MyAccountPage, etc.)
│       │   ├── testBase/                    # BaseClass (WebDriver setup, teardown, screenshots, helpers)
│       │   ├── testCases/                   # TestNG test classes (Registration, Login, Data-Driven)
│       │   └── utilities/                   # ConfigReader, DataProviders, ExcelUtility, ExtentReportManager
│       └── resources/
│           ├── config.properties            # Application URL, browser, and environment settings
│           └── log4j2.xml                   # Log4j2 appender and ThreadContext routing configuration
├── reports/                                 # Generated timestamped ExtentReports (HTML)
├── screenshots/                             # Captured failure screenshots
└── logs/                                    # Generated Log4j2 execution logs
```

---

## 🚀 Getting Started

### Prerequisites

Ensure the following tools are installed and configured in your system `PATH`:

- **Java JDK 11** or higher
- **Apache Maven 3.8+**
- **Git**
- **Docker Desktop** *(optional — required only for Docker Selenium Grid execution)*

Verify your local setup:

```bash
java -version
mvn -version
```

### Installation

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework.git](https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework.git)
   cd opencart-selenium-testng-framework
   ```

2. **Resolve dependencies and compile:**
   ```bash
   mvn clean test-compile
   ```

3. **Review environment properties:**
   Update `src/test/resources/config.properties` with your OpenCart application URL, default credentials, and execution environment settings.

---

## ▶ Running Tests

### 1. Run via Maven CLI

```bash
# Execute the full configured TestNG suite
mvn clean test

# Execute a specific TestNG XML file
mvn clean test -DsuiteXmlFile=testng.xml

# Execute a single test class
mvn clean test -Dtest=testCases.LoginTest

# Execute specific TestNG groups
mvn clean test -Dgroups=Sanity
mvn clean test -Dgroups=Regression
mvn clean test -Dgroups=Master
mvn clean test -Dgroups=Datadriven
```

### 2. Run from IDE (IntelliJ IDEA / Eclipse)

1. Open the project as a Maven project and allow dependencies to index.
2. Open `testng.xml`, configure your target `<parameter name="browser" value="chrome"/>` (`chrome`, `edge`, or `firefox`) and `<groups>` selection.
3. Right-click `testng.xml` and select **Run**.

---

## 🐳 Running on Docker Selenium Grid

The included `docker-compose.yml` provisions a **Selenium Grid Hub** along with **Chrome** and **Firefox** browser nodes for isolated cross-browser execution.

1. **Start the Selenium Grid containers in detached mode:**
   ```bash
   docker compose up -d
   ```

2. **Verify Grid availability:**
   Open `http://localhost:4444` in your browser and confirm the Hub and browser nodes are registered and ready.

3. **Execute the Grid suite:**
   Ensure `config.properties` / `testng.xml` points to the remote Grid execution mode (`http://localhost:4444`), then run:
   ```bash
   mvn clean test
   ```

4. **Tear down containers after execution:**
   ```bash
   docker compose down
   ```

---

## 📊 Reports & Logs

| Artifact | Output Directory | Behavior & Details |
| :--- | :--- | :--- |
| **ExtentReports (Spark HTML)** | `/reports/` | Timestamped HTML report generated per run and automatically opened in the default browser upon suite completion |
| **Failure Screenshots** | `/screenshots/` | Captured automatically via `BaseClass` when a test fails and embedded directly inside the ExtentReport |
| **Log4j2 Execution Logs** | `/logs/` | Structured logs configured in `log4j2.xml` with per-test-case routing via `ThreadContext` |
| **Maven Surefire Reports** | `/target/surefire-reports/` | Standard XML and HTML execution summaries generated by Maven |

---

## 🔧 Extending the Framework

To add a new page or automated test scenario:

1. **Create a Page Object:** Add a new class under `src/test/java/pageObjects/` extending the base page constructor (`PageFactory.initElements(driver, this)`).
2. **Add Test Data (if data-driven):** Add a new sheet or workbook under `testData/` and expose a `@DataProvider` method in `utilities/DataProviders.java`.
3. **Write the Test Class:** Create a TestNG class under `src/test/java/testCases/` extending `BaseClass` and tag `@Test` methods with appropriate groups (`Sanity`, `Regression`, `Master`, `Datadriven`).
4. **Register in `testng.xml`:** Add the test class to `testng.xml` and run `mvn clean test`.

---

## ⚠ Troubleshooting

| Issue | Resolution |
| :--- | :--- |
| **WebDriver session fails locally** | Confirm the target browser (Chrome, Edge, or Firefox) is installed and up to date on your machine |
| **Docker Grid connection refused** | Run `docker compose up -d` and verify `http://localhost:4444` shows active nodes before starting `mvn clean test` |
| **Excel `FileNotFoundException`** | Check that the `.xlsx` file path in `DataProviders.java` matches the exact filename inside `testData/` |
| **Report does not auto-open in CI/headless** | Inspect the generated HTML file directly inside `/reports/` if running on an environment without a desktop GUI |

---

## 👨‍💻 Author

**G Kalyan Kumar**  
*QA Tech Lead & Test Automation Engineer*

- **GitHub:** [@kalyan-gogulamudi](https://github.com/kalyan-gogulamudi)
- **Repository:** [opencart-selenium-testng-framework](https://github.com/kalyan-gogulamudi/opencart-selenium-testng-framework)
