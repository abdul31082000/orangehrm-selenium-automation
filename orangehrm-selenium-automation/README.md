# OrangeHRM Web Automation Framework

> UI Test Automation Framework for [OrangeHRM HR Portal](https://opensource-demo.orangehrmlive.com)  
> **Stack:** Selenium WebDriver 4 + Java 17 + TestNG + Page Object Model + ExtentReports

---

## Project Structure

```
orangehrm-selenium-automation/
├── pom.xml                          # Maven dependencies
├── testng.xml                       # TestNG suite (Smoke + Regression)
├── src/
│   ├── main/java/com/orangehrm/
│   │   ├── base/
│   │   │   └── BaseClass.java       # Browser setup, teardown, screenshot on failure
│   │   ├── pages/                   # Page Object Model classes
│   │   │   ├── LoginPage.java
│   │   │   ├── DashboardPage.java
│   │   │   ├── PimPage.java
│   │   │   ├── LeavePage.java
│   │   │   └── MyInfoPage.java
│   │   └── utils/
│   │       ├── ConfigReader.java    # Reads config.properties
│   │       ├── ExtentReportManager.java
│   │       └── ScreenshotUtil.java
│   └── test/
│       ├── java/com/orangehrm/tests/
│       │   ├── LoginTest.java       # 5 test cases
│       │   ├── DashboardTest.java   # 4 test cases
│       │   ├── PimTest.java         # 4 test cases
│       │   ├── LeaveTest.java       # 4 test cases
│       │   └── MyInfoTest.java      # 3 test cases
│       └── resources/
│           └── config.properties    # URL, credentials, timeouts
└── test-output/
    ├── ExtentReport.html            # Generated after test run
    └── screenshots/                 # Auto-captured on failure
```

---

## Test Coverage — 16 Test Cases across 5 Modules

| Module | TC ID | Test Case | Type |
|--------|-------|-----------|------|
| Login | TC_LG_01 | Valid login redirects to dashboard | Positive |
| Login | TC_LG_02 | Invalid password shows error message | Negative |
| Login | TC_LG_03 | Empty username shows required validation | Negative |
| Login | TC_LG_04 | Empty password shows required validation | Negative |
| Login | TC_LG_05 | Wrong username & password rejected | Negative |
| Dashboard | TC_DS_01 | Dashboard loads with correct title | Positive |
| Dashboard | TC_DS_02 | All navigation menu items visible | Positive |
| Dashboard | TC_DS_03 | PIM menu navigates to PIM module | Positive |
| Dashboard | TC_DS_04 | Logout redirects to login page | Positive |
| PIM | TC_PM_01 | Employee list page loads correctly | Positive |
| PIM | TC_PM_02 | Add new employee with valid data | Positive |
| PIM | TC_PM_03 | Search by valid name returns results | Positive |
| PIM | TC_PM_04 | Search invalid name shows No Records | Negative |
| Leave | TC_LV_01 | Leave module loads from dashboard | Positive |
| Leave | TC_LV_02 | Apply Leave tab navigates correctly | Positive |
| Leave | TC_LV_03 | Leave List tab navigates correctly | Positive |
| Leave | TC_LV_04 | Empty form submission shows validation | Negative |
| My Info | TC_MI_01 | My Info page loads after navigation | Positive |
| My Info | TC_MI_02 | First Name field visible | Positive |
| My Info | TC_MI_03 | First Name field pre-filled | Positive |

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+
- Google Chrome (latest)

### Setup
```bash
git clone https://github.com/abdul31082000/orangehrm-selenium-automation.git
cd orangehrm-selenium-automation
```

### Run All Tests
```bash
mvn test
```

### Run Only Smoke Tests
```bash
mvn test -Dgroups=smoke
```

### Run Only Regression Tests
```bash
mvn test -Dgroups=regression
```

### View Report
Open `test-output/ExtentReport.html` in your browser.

---

## Tech Stack
| Tool | Version | Purpose |
|------|---------|---------|
| Java | 17 | Programming language |
| Selenium WebDriver | 4.18.1 | Browser automation |
| TestNG | 7.9.0 | Test framework |
| WebDriverManager | 5.7.0 | Auto browser driver setup |
| ExtentReports | 5.1.1 | HTML test reports |
| Maven | 3.8+ | Build & dependency management |

---

## Design Pattern
**Page Object Model (POM)** — Each web page has its own Page class.  
Test classes only call page methods — no locators in test code.

---

*Built by Abdul Basith | QA Automation Engineer*
