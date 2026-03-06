# 🚀 GoogleStore-Automation-Framework

An industrial-grade E-Commerce Automation Framework built using the **Page Object Model (POM)** pattern. This project demonstrates expertise in UI automation, synchronization, and version control.

## 🛠 Tech Stack
* **Language:** Java 25 (OpenJDK)
* **Automation Tool:** Selenium WebDriver 4.18.1
* **Test Framework:** TestNG
* **Build Tool:** Maven
* **Version Control:** Git & GitHub

## 🏗 Project Architecture
The project follows a clean, modular structure as mentioned in professional QA standards:
* **BaseTest:** Handles browser lifecycle (Setup/Teardown) and ChromeOptions.
* **Page Object Model:** Separates UI locators from test logic for high maintainability.
* **Synchronization:** Implements Explicit Waits to handle dynamic web elements and race conditions.

## 🧪 Scenarios Covered
1. **Positive Login:** Verifying access for `standard_user`.
2. **Negative Login:** Verifying error handling for `locked_out_user`.
3. **Product Flow:** Automating product selection and navigation using advanced XPaths.

## 🚀 How to Run
1. Clone the repo: `git clone https://github.com/YOUR_USERNAME/GoogleStore-Automation-Framework.git`
2. Open in IntelliJ IDEA.
3. Reload Maven dependencies via `pom.xml`.
4. Run `src/test/java/com/googlestore/tests/LoginTest.java`.

---
*Note: This project was developed as part of a 4-week intensive software testing mastery program.*